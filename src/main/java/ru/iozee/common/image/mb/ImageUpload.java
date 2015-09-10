package ru.iozee.common.image.mb;

import org.primefaces.event.FileUploadEvent;


public interface ImageUpload {
  void handleUpload(FileUploadEvent event);

  void resetUploadedFiles();
}
