package ru.iozee.easprint.vaadin.components;

import com.vaadin.data.fieldgroup.BeanFieldGroup;
import com.vaadin.data.fieldgroup.FieldGroup;
import com.vaadin.data.validator.RegexpValidator;
import com.vaadin.server.ErrorMessage;
import com.vaadin.ui.*;
import org.apache.commons.lang3.StringEscapeUtils;
import org.jsoup.Jsoup;
import org.vaadin.csvalidation.CSValidator;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.vaadin.utils.Notifier;
import ru.iozee.easprint.vaadin.utils.TabManager;

public class ClientsForm extends CustomComponent {

  private class FieldBuilder {
    private Field field;

    private FieldBuilder(String caption, String name) {
      field = form.buildAndBind(caption, name);
    }

    private FieldBuilder setRequired(boolean required) {
      if (required) {
        field.setRequiredError("Заполните обязательное поле \"" + field.getCaption() + "\"");
      }
      field.setRequired(required);
      return this;
    }

    private FieldBuilder setRegExp(String regExp, String regExpErrorMessage) {
      // The regular expression for validation
      AbstractTextField abstractTextField = (AbstractTextField) field;
      // Validate the on client-side
      final CSValidator validator = new CSValidator();
      validator.extend(abstractTextField);
      validator.setRegExp(regExp);
      validator.setErrorMessage(regExpErrorMessage);
      // Validate the on server-side using the same regular expression
      abstractTextField.addValidator(new RegexpValidator(regExp, regExpErrorMessage));
      return this;
    }

    private void build() {
      clientsLayout.addComponent(field);
    }
  }

  private AbstractOrderedLayout clientsLayout;

  private BeanFieldGroup<Client> form;

  public ClientsForm(final Client item, final VerticalLayout clientsLayout, final MyVaadinTable table, final ClientService service, final TabSheet.Tab tab, final TabManager tabManager) {
    this.clientsLayout = clientsLayout;

    FormLayout formLayout = new FormLayout();
    formLayout.setSizeUndefined();

    form = new BeanFieldGroup<Client>(Client.class);
    form.setItemDataSource(item);
    new FieldBuilder("Имя", "name").setRequired(true).build();
    new FieldBuilder("Email", "email").build();
    new FieldBuilder("Телефон", "phoneFirst").build();
    new FieldBuilder("Моб. телефон", "mobileFirst").build();

    HorizontalLayout hl = new HorizontalLayout();
    formLayout.addComponent(hl);
    Button saveButton = new Button("Сохранить");
    hl.addComponent(saveButton);
    saveButton.addClickListener(new Button.ClickListener() {
      @Override
      public void buttonClick(Button.ClickEvent clickEvent) {
        try {
          form.commit();
          service.update(form.getItemDataSource().getBean());
          table.refresh(service);
          tab.setCaption("Клиент: " + form.getItemDataSource().getBean().getName());
          Notifier.notifyChanged();
        } catch (FieldGroup.CommitException e) {
          for (Field field : form.getFields()) {
            ErrorMessage errMsg = ((AbstractField) field).getErrorMessage();
            if (errMsg != null) {
              Notifier.notify(Jsoup.parse(StringEscapeUtils.unescapeHtml4(errMsg.getFormattedHtmlMessage())).text());
            }
          }
        }
      }
    });

    Button closeButton = new Button("Закрыть");
    hl.addComponent(closeButton);
    closeButton.addClickListener(new Button.ClickListener() {
      @Override
      public void buttonClick(Button.ClickEvent clickEvent) {
        tabManager.closeCurrentTab();
      }
    });

    setCompositionRoot(formLayout);
  }
}