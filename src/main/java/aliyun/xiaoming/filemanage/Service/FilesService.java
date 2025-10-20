package aliyun.xiaoming.filemanage.Service;

import aliyun.xiaoming.filemanage.EntityClass.FilePojo;
import aliyun.xiaoming.filemanage.EntityClass.FileUploadDTO;

import java.io.IOException;

public interface FilesService {
    FilePojo uploadFile(FileUploadDTO uploadDTO) throws IOException;
}
