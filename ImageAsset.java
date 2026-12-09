public class ImageAsset extends Asset { //ImageAsset은 Asset을 상속받음
    private String resolution;

    public String getResolution() {
        return resolution;
    }

    public ImageAsset(String name, int fileSize,String resolution)  {

        super(name,fileSize); //이름과 용량은 부모 클래스가 관리
        this.resolution = resolution;

    }

    public void setResolution(String resolution) {

        this.resolution = resolution;
    }

    public void showInfo() { //해상도
        super.showInfo();// 부모 메서드 호출 -> 이름, 용량 출력
        System.out.println("해상도:"  + resolution );
    }

}
