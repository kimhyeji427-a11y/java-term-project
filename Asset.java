public class Asset {
    protected String name;

    public Asset(String name) {
        this.name = name;
    }
    protected int fileSize;

    public Asset(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getName() {
        return name;
    }
    public int getFileSize() {

        return fileSize;
    }

    public void showInfo() { //이름, 파일 용량 입력
        System.out.println("이름:" + name );
        System.out.println("파일용량:" + fileSize + "KB" );
    }
}
