package ru.iozee.common.file;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public interface FileService {

    File getFileById(String id);

    String uploadFile(InputStream inputStream, String path) throws IOException;

}
