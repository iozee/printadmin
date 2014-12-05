package ru.iozee.common.file;

import java.io.IOException;
import java.io.InputStream;

/**
 * @author izerenev
 *         Date: 24.03.2014
 */
public class FileServiceGoogleDriveImpl implements FileService {

  private static final String CLIENT_ID = "YOUR_CLIENT_ID";

  private static final String CLIENT_SECRET = "YOUR_CLIENT_SECRET";

  private static final String REDIRECT_URI = "urn:ietf:wg:oauth:2.0:oob";

  @Override
  public java.io.File getFileById(String id) {
    return null;
  }

  @Override
  public String uploadFile(InputStream inputStream, String path) throws IOException {
    return null;
  }
}
