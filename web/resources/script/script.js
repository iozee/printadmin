var formEdited = false;

jQuery(document).ready(function () {
  jQuery("form.editMonitor").on("keyup", "input", function (event) {
    if (event.which != 13 && event.which != 27) {
      formEdited = true;
    }
  });

  var bodyElement = jQuery("body");

  bodyElement.on("mouseup", "li.ui-selectonemenu-item:not(.ui-state-highlight)", function (event) {
    formEdited = true;
  });

  bodyElement.on("mouseup", ".ui-widget-overlay", function () {
    closeEditDialog();
  }).keyup(function (event) {
    // close on escape
    if (event.which == 27) {
      closeEditDialog();
    }
  });
  /*
   jQuery("form").keypress(function (event) {
   if (event.which == 13) {
   event.preventDefault();
   }
   }); */
});

function resetOrdersFilterByStatus() {
  jQuery('#orderTableForm\\:orderTable\\:orderStatusMenu_input').val('');
  jQuery('#orderTableForm\\:orderTable\\:orderStatusMenu_label').html('').append('&nbsp;');
  PF('ordersTable').filter()
}

function filterOrdersByStatus(status) {
  jQuery('#orderTableForm\\:orderTable\\:orderStatusMenu_input').val(status);
  jQuery('#orderTableForm\\:orderTable\\:orderStatusMenu_label').html('').append(status);
  PF('ordersTable').filter()
}

Array.max = function (array) {
  return Math.max.apply(Math, array);
};

function closeConfirm() {
  PF('editMonitorAlert').hide();
  formEdited = false;
  closeClosestDialog();
}

function closeEditDialog() {
  if (formEdited) {
    PF("editMonitorAlert").show();
  } else {
    closeClosestDialog();
  }
}

function closeClosestDialog() {
  var dialogs = jQuery('div.ui-dialog.ui-overlay-visible');
  var zIndexes = dialogs.map(function () {
    return jQuery(this).zIndex();
  }).get();

  dialogs.filter(function () {
    return jQuery(this).css('z-index') == Array.max(zIndexes);
  }).each(function () {
    jQuery(this).find(".ui-dialog-titlebar-close").click();
  });
  formEdited = false;
}
/*
 PrimeFaces.locales ['ru'] = {
 closeText: 'Закрыть',
 prevText: 'Назад',
 nextText: 'Вперёд',
 monthNames: ['Январь', 'Февраль', 'Март', 'Апрель', 'Май', 'Июнь', 'Июль', 'Август', 'Сентябрь', 'Октябрь', 'Ноябрь', 'Декабрь'],
 monthNamesShort: ['Янв', 'Фев', 'Мар', 'Апр', 'Май', 'Июн', 'Июл', 'Авг', 'Сен', 'Окт', 'Ноя', 'Дек'],
 dayNames: ['Воскресенье', 'Понедельник', 'Вторник', 'Среда', 'Четверг', 'Пятница', 'Субота'],
 dayNamesShort: ['Воск', 'Пон', 'Вт', 'Ср', 'Четв', 'Пят', 'Суб'],
 dayNamesMin: ['В', 'П', 'Вт', 'С ', 'Ч', 'П ', 'Сб'],
 weekHeader: 'Неделя',
 firstDay: 1,
 isRTL: false,
 showMonthAfterYear: false,
 yearSuffix: '',
 timeOnlyTitle: 'Только время',
 timeText: 'Время',
 hourText: 'Час',
 minuteText: 'Минута',
 secondText: 'Секунда',
 currentText: 'Сегодня',
 ampm: false,
 month: 'Месяц',
 week: 'неделя',
 day: 'День',
 allDayText: 'Весь день'
 };
 */

PrimeFacesExt.locales.Timeline['ru'] = {
  'MONTHS': ["Январь", "Февраль", "Март", "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"],
  'MONTHS_SHORT': ["Янв", "Фев", "Мар", "Апр", "Май", "Июн", "Июл", "Авг", "Сен", "Окт", "Ноя", "Дек"],
  'DAYS': ["Воскресенье", "Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота"],
  'DAYS_SHORT': ["Вос", "Пон", "Втo", "Срe", "Чет", "Пят", "Суб"],
  'ZOOM_IN': "Увeличить",
  'ZOOM_OUT': "Умeньшить",
  'MOVE_LEFT': "Сдвинуть налeво",
  'MOVE_RIGHT': "Сдвинуть направо",
  'NEW': "Новый",
  'CREATE_NEW_EVENT': "Создать новоe событиe"
};


function requestFullScreen(element) {
  var requestMethod = element.requestFullScreen || element.webkitRequestFullScreen || element.mozRequestFullScreen || element.msRequestFullScreen;
  if (requestMethod) {
    requestMethod.call(element);
  } else if (typeof window.ActiveXObject !== "undefined") { // Older IE.
    var wscript = new ActiveXObject("WScript.Shell");
    if (wscript !== null) {
      wscript.SendKeys("{F11}");
    }
  }
}

function hideError() {
  $('.ui-state-error').removeClass('ui-state-error');
}

function closeEditable(dialogId) {
  PF('\'' + orderSearchDialog + '\'').hide();
  formEdited = false;
}