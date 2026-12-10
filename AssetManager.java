import java.util.Scanner;
import java.io.*;
public class AssetManager { //자산등록, 목록 조회, 저장, 불러오기
    private ImageAsset assets[] = new ImageAsset[100]; //자산 최대 100개까지 등록 가능
    private static Scanner scanner = new Scanner(System.in); //사용자 입력을 받기 위한 Scanner
    private int count = 0;

    public void addAsset() {
        System.out.println("이미지 이름:");
        String name = scanner.nextLine();

        if (name.isBlank()) {
            System.out.println("이미지 이름을 입력해주세요.");
            return;
        }

        for (int i = 0; i < assets.length; i++) {
            if (assets[i] != null && assets[i].getName().equals(name)) {
                System.out.println("이미 등록된 이미지 이름입니다.");
                return;
            }
        }
        if (count >= assets.length) {
            System.out.println("이미지 자산은 최대 100까지 등록할 수 있습니다.");
            return;
        }
        System.out.println("용량:");
        int fileSize;
        try {
            fileSize = Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("용량은 숫자로 입력해주세요. ");
            return;
        }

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
                count = count + 1; //저장 성공 0 -> +1
                break;
            }
        }
    }

    public void showAllAssets() {
        System.out.println("------------");
        System.out.println("자산 목록");
        System.out.println("-------------");

        boolean hasAsset = false;
        for (int i = 0; i < assets.length; i++) {
            if (assets[i] != null) {
                Asset asset = assets[i];
                asset.showInfo();
                hasAsset = true;
            }
        }
        if (!hasAsset) { //동록된 자산이 없을 경우
            System.out.println("등록된 자산이 없습니다.");
        }

    }

    public boolean saveToFile() {
        boolean saved = false;

        FileWriter fw = null;
        BufferedWriter bw = null;
        try {
            fw = new FileWriter("asset.txt"); //생성할 파일 명을 넣어줌
            bw = new BufferedWriter(fw); //파일을 쓸 때는 버퍼 이용함

            for (int i = 0; i < assets.length; i++) {
                if (assets[i] != null) {
                    ImageAsset asset = assets[i];

                    String content = asset.getName();
                    content = content + "," + asset.getFileSize();
                    content = content + "," + asset.getResolution();

                    bw.write(content);
                    bw.newLine();
                }
            }
            bw.flush();//버퍼의 내용을 파일에 씀
            saved = true;
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
            } catch (IOException e) {
                System.out.println("Bufferedwriter를 종료할 떄 에러 발생: " + e);
                saved = false;
            }
        }
        return saved;
    }

    public void loadFromFile() {
        File file = new File("asset.txt");

        if (!file.exists()) {
            return;
        }
        FileReader rw = null;
        BufferedReader br = null;
        try { //파일 읽기
            rw = new FileReader("asset.txt");
            br = new BufferedReader(rw);

            assets = new ImageAsset[100];
            count = 0;

            String readLine = null; //파일 한줄 씩 읽기
            while ((readLine = br.readLine()) != null) {
                if (count >= assets.length) {
                    break;
                }
                String[] Assetassets = readLine.split(",",-1);

                String name = Assetassets[0];
                int fileSize = Integer.parseInt(Assetassets[1]);
                String resolution = Assetassets[2];

                ImageAsset newAsset = new ImageAsset(name, fileSize, resolution);
                assets[count] = newAsset;
                count = count + 1;
            }
        } catch (IOException e) {
            System.out.println(e);
        } finally {
            try {
                rw.close();
            } catch (IOException e) {
            }
            try {
                br.close();
            } catch (IOException e) {
            }
        }
    }

    public void main() {
        loadFromFile();

        while (true) {
            System.out.println("1. 이미지 자산 등록 ");
            System.out.println("2. 전체 목록 조회");
            System.out.println("3. 자산 정보 저장");
            System.out.println("4.자산 정보 불러오기");
            System.out.println("5. 종료");

            int selNum;
            try {
                selNum = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
               System.out.println("숫자를 입력하세요");
               continue;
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
                    if (saveToFile()) {
                        System.out.println("프로그램 종료");
                        return;
                    }
                    System.out.println("저장에 실패하였습니다. 메뉴로 돌아갑니다.");
                    break;
                default:
                    System.out.println("1~5번 중에 선택하세요.");
                    break;
                }
            }
        }
    }

