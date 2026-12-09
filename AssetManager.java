import java.util.Scanner;
public class AssetManager { //자산등록, 목록 조회, 저장, 불러오기
    private ImageAsset assets [] = new ImageAsset[100]; //자산 최대 100개까지 등록 가능
    private static Scanner scanner = new Scanner(System.in); //사용자 입력을 받기 위한 Scanner
    private int count = 0;

    public void addAsset() {
        System.out.println("이미지 이름:");
        String name = scanner.nextLine();

        System.out.println("용량:");
        int fileSize = Integer.parseInt(scanner.nextLine());
        if (fileSize <= 0) {
            System.out.println("용량은 0보다 커야 합니다.");
            return;
        }

        System.out.println("해상도:");
        String resolution = scanner.nextLine();

        ImageAsset newAsset = new ImageAsset(name, fileSize, resolution); //객체 생성

        for (int i = 0; i < assets.length; i++) { //배열의 빈 자리에 저장
            if (assets[i] == null) {
                assets[i] = newAsset;
                System.out.println("결과: 등록되었습니다.");
                count +1; //저장 성공 0 -> 1
                break;
            }
        }
    }
    public void showAllAssets() {

    }
    public void saveToFile() {

    }
    public void loadFromFile() {

    }
    public void main() {
        while (true) {
            System.out.println("1. 이미지 자산 등록 ");
            System.out.println("2. 전체 목록 조회");
            System.out.println("3. 자산 정보 저장");
            System.out.println("4.자산 정보 불러오기");
            System.out.println("5. 종료");

            int selNum = 0;
            try {
                selNum = Integer.parseInt(scanner.nextLine());
            }
                catch (Exception e) {
                    //잘못된 입력 처리
                }
                switch (selNum) {
                case 1:
                    addAsset();
                    break;
                case 2:
                    showAllAssets();
                    break;
                case 3:
                    saveToFile();
                    break;
                case 4:
                    loadFromFile();
                    break;
                case 5:
                    saveToFile();
                    System.out.println("프로그램 종료");
                    return;
                default:
                    break;
            }
        }
    }
}