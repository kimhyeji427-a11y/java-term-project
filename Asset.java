public class Asset {
    protected String name; //필드 선언
    protected int fileSize;

    protected Asset(String name, int fileSize) { //생성자 선언
        this.name = name;
        this.fileSize = fileSize;
    }

    public String getName() {

        return name;

    }
    public int getFileSize() {
        return fileSize;
    }

    public void showInfo() { //이름, 파일 용량 출력
        System.out.println("이름:" + name );
        System.out.println("파일용량:" + fileSize + "KB" );
    }
}
