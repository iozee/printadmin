var statusDlgTimer = null;

function showStatusDialog() {
  if (statusDlgTimer === null) {
    statusDlgTimer = setTimeout("PF('statusDialog').show()", 700);
  }
}

function hideStatusDialog() {
  if (statusDlgTimer !== null) {
    clearTimeout(statusDlgTimer);
    PF('statusDialog').hide();
    statusDlgTimer = null;
  }
}

var formEdited = false;

jQuery(document).ready(function () {
  jQuery("form.editMonitor").on("keyup", "input", function (event) {
    if (event.which != 13 && event.which != 27) {
      formEdited = true;
    }
  });

  jQuery("body").on("mouseup", ".ui-widget-overlay", function () {
    closeEditDialog();
  });

  jQuery("body").keyup(function (event) {
    switch (event.which) {
      /*case 13:
       event.preventDefault();
       return;*/
      case 27:    // close on escape
        closeEditDialog();
        return;
    }
  });
});

function hideModals() {
  jQuery(".ui-dialog-titlebar-close").click();
}

function closeEditDialog() {
  if (formEdited) {
    PF("editMonitorAlert").show();
  } else {
    jQuery(".ui-dialog-titlebar-close").click();
  }
}

