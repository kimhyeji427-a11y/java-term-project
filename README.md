# 디지털 자산 관리 시스템

## 01 ·  프로젝트 소개

### 목적

이미지 파일의 정보를 한곳에 기록하고 확인하고 싶은 사용자를 위한 디지털 자산 관리 프로그램이다.

이미지의 이름, 파일 용량, 해상도를 등록하고 목록으로 조회할 수 있도록 한다.

### 주요 기능

| 기능 | 설명 |
|---|---|
| 이미지 자산 등록 | 이미지의 이름, 파일 용량, 해상도를 입력하여 등록한다. |
| 전체 목록 조회 | 등록된 모든 이미지 자산의 정보를 출력한다. |
| 정보 저장 | 등록한 자산 정보를 텍스트 파일에 저장한다. |
| 정보 불러오기 | 프로그램을 다시 실행하면 저장된 자산 정보를 불러온다. |

### 운영 규칙

1. 이미지 이름은 비어 있거나 공백으로만 이루어질 수 없다.
2. 파일 용량은 KB 단위의 양의 정수로 입력한다.
3. 해상도는 `1920x1080`과 같은 형태로 입력하며, 문자열로 관리한다.
4. 같은 이름의 자산은 중복으로 등록할 수 없다.
5. 자산은 최대 100개까지 등록할 수 있다.
6. 등록된 자산이 없으면 “등록된 자산이 없습니다.”라는 안내를 출력한다.
7. 종료 메뉴를 선택하면 자산 정보를 저장하고, 저장에 성공하면 프로그램을 종료한다.
8. 처음 실행하여 저장 파일이 없으면 빈 목록으로 시작한다.
9. 잘못된 입력이나 파일 처리 오류가 발생하면 안내 메시지를 출력한다.

## 02 ·  객체와 설계

### 핵심 객체의 역할

| 클래스명 | 역할과 책임 | 상태 — 주요 변수 | 행동 — 주요 메서드 |
|---|---|---|---|
| `Asset` | 디지털 자산의 공통 정보를 관리하는 부모 클래스 | `name`: 자산 이름<br>`fileSize`: 파일 용량 | `getName()`: 이름 반환<br>`getFileSize()`: 용량 반환<br>`showInfo()`: 기본 정보 출력 |
| `ImageAsset` | `Asset`을 상속받아 이미지의 해상도를 추가로 관리하는 자식 클래스 | `resolution`: 이미지 해상도 | `getResolution()`: 해상도 반환<br>`showInfo()`: 이름·용량·해상도 출력 |
| `AssetManager` | 이미지 자산들을 보관하고 메뉴 실행과 파일 저장을 담당하는 클래스 | `assets`: 이미지 자산 배열<br>`count`: 등록된 자산 수 | `addAsset()`: 등록<br>`showAllAssets()`: 전체 조회<br>`saveToFile()`: 저장<br>`loadFromFile()`: 불러오기<br>`main()`: 프로그램 실행 |

### 상속 관계

`ImageAsset`은 `Asset`을 상속받는다.

이미지도 디지털 자산의 한 종류이므로 부모 클래스의 이름과 파일 용량을 물려받고, 이미지에 필요한 해상도 정보를 추가한다.

부모 클래스의 `showInfo()`는 이름과 파일 용량을 출력한다. 자식 클래스에서는 이 메서드를 재정의하여 해상도도 함께 출력하도록 한다. 이를 통해 **상속과 메서드 오버라이딩**을 적용한다.

`AssetManager`는 여러 `ImageAsset` 객체를 배열에 보관하고 관리한다.

### 클래스 다이어그램

![Asset, ImageAsset, AssetManager의 클래스 다이어그램](docs/class-diagram-readable.svg)

`ImageAsset`은 `Asset`을 상속하고, `AssetManager`는 `ImageAsset` 객체를 배열에 최대 100개까지 보관한다.

### 순차 다이어그램

#### 이미지 자산 등록

```mermaid
sequenceDiagram
    actor U as 사용자
    participant M as AssetManager
    participant I as ImageAsset
    participant A as Asset

    U->>M: 메뉴 1 선택
    M->>M: main()에서 addAsset() 호출
    M-->>U: 이미지 이름 요청
    U->>M: 이름 입력
    Note over M: 빈 이름, 중복 이름, 등록 한도 확인
    M-->>U: 용량 요청
    U->>M: 용량 입력
    Note over M: 용량이 양의 정수인지 확인
    M-->>U: 해상도 요청
    U->>M: 해상도 입력
    M->>I: new ImageAsset(name, fileSize, resolution)
    I->>A: super(name, fileSize)
    A-->>I: 이름과 용량 초기화 완료
    I->>I: 해상도 저장
    I-->>M: 객체 생성 완료
    M->>M: 배열의 빈 칸에 객체 저장
    M-->>U: 등록 완료 안내
    M->>M: count 증가
```

### 설계 이유

- `Asset`에는 자산의 공통 정보를 모아 중복된 코드를 줄이도록 했다.
- `ImageAsset`에는 이미지에 필요한 해상도를 추가하여 부모 클래스와 자식 클래스의 역할을 구분했다.
- `AssetManager`에는 여러 자산의 등록, 조회, 저장 기능을 모아 관리하기 쉽게 했다.
- `AssetManager`에 `main()`을 작성하여 총 세 개의 Java 파일로 구성했다.

## 03 ·  동작 확인

### 주요 기능별 구현

각 실행 화면의 큰 글씨 이미지는 Java 프로그램을 실행해 확인한 입력과 출력을 정리한 것이다. 각 항목의 링크에서 실제 IntelliJ 실행 화면도 볼 수 있다.

#### 1. 이미지 자산 등록

- **기능명 및 설명** — 메뉴 `1`에서 이름, 용량, 해상도를 입력해 이미지 자산을 등록한다. 빈 이름, 중복 이름, 양의 정수가 아닌 용량은 등록할 수 없다. 등록 한도는 100개다.
- **핵심 코드와 설명** — 입력값 검사를 통과하면 `ImageAsset`을 만들고 배열의 첫 빈 칸에 저장한다. 등록에 성공하면 `count`를 1 증가시킨다.

```java
ImageAsset newAsset = new ImageAsset(name, fileSize, resolution); //객체 생성

for (int i = 0; i < assets.length; i++) { //배열의 빈 자리에 저장
    if (assets[i] == null) {
        assets[i] = newAsset;
        System.out.println("결과: 등록되었습니다.");
        count = count + 1; //저장 성공 0 -> +1
        break;
    }
}
```

**실행 화면**

![메뉴 1에서 포스터의 이름, 용량과 해상도를 입력한 뒤 등록이 완료된 실행 결과](docs/feature-01-register-output.svg)

[IntelliJ 실행 화면 원본](docs/feature-01-register.png)

**결과** — 메뉴 `1`에서 포스터 · `64 KB` · `1920x1080` 입력 → 등록 완료.

#### 2. 전체 목록 조회

- **기능명 및 설명** — 메뉴 `2`를 선택하면 등록한 이미지의 이름, 파일 용량, 해상도를 조회한다. 목록이 비어 있으면 안내 문구를 출력한다.
- **핵심 코드와 설명** — 배열의 각 칸을 확인하며 객체가 있는 칸에서 `showInfo()`를 호출한다. 변수의 타입은 `Asset`이고 실제 객체는 `ImageAsset`이므로, 재정의한 `showInfo()`가 실행되어 해상도도 표시된다.

```java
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
```

**실행 화면**

![메뉴 2에서 포스터, 64KB, 1920x1080이 표시된 실행 결과](docs/feature-02-list-output.svg)

[IntelliJ 실행 화면 원본](docs/feature-02-list.png)

**결과** — 메뉴 `2` 입력 → 포스터의 이름, 파일 용량, 해상도 표시.

#### 3. 자산 정보 저장

- **기능명 및 설명** — 메뉴 `3`을 선택하면 현재 목록을 `asset.txt`에 저장한다. 메뉴 `5`에서는 저장이 성공하면 프로그램을 종료한다.
- **핵심 코드와 설명** — 등록된 자산의 이름, 용량, 해상도를 쉼표로 연결하고, `BufferedWriter`로 자산마다 한 줄씩 파일에 쓴다.

```java
String content = asset.getName();
content = content + "," + asset.getFileSize();
content = content + "," + asset.getResolution();

bw.write(content);
bw.newLine();
```

**실행 화면**

![메뉴 3을 선택하고 asset.txt에서 포스터,64,1920x1080을 확인한 실행 결과](docs/feature-03-save-output.svg)

[IntelliJ 실행 화면 원본](docs/feature-03-save.png)

**결과** — 메뉴 `3` 입력 → `asset.txt`에 `포스터,64,1920x1080` 저장.

#### 4. 자산 정보 불러오기

- **기능명 및 설명** — 시작할 때와 메뉴 `4`를 선택했을 때 `asset.txt`를 읽어 목록을 복원한다. 파일이 없으면 불러오기 없이 메뉴가 열린다.
- **핵심 코드와 설명** — 파일에서 읽은 한 줄을 쉼표로 나눈 뒤 용량을 정수로 바꾸고 `ImageAsset`을 만들어 배열에 넣는다. `split()`에 `-1`을 넣어 해상도가 비어 있어도 마지막 칸을 유지한다.

```java
String[] Assetassets = readLine.split(",",-1);

String name = Assetassets[0];
int fileSize = Integer.parseInt(Assetassets[1]);
String resolution = Assetassets[2];

ImageAsset newAsset = new ImageAsset(name, fileSize, resolution);
assets[count] = newAsset;
count = count + 1;
```

**실행 화면**

![재실행 후 메뉴 4로 불러오고 메뉴 2에서 저장한 포스터 정보가 표시된 실행 결과](docs/feature-04-load-output.svg)

[IntelliJ 실행 화면 원본](docs/feature-04-load.png)

**결과** — 재실행 후 메뉴 `4`로 불러오고 `2`로 조회 → 저장한 포스터 정보 표시.

### 테스트 결과

| 확인할 상황 | 예상 결과 | 실제 결과 |
|---|---|---|
| 저장 파일이 없는 첫 실행 | 빈 목록으로 시작한다. | 전체 조회를 선택하니 “등록된 자산이 없습니다.”가 출력됐다. |
| 이미지 등록 및 전체 조회 | 이름, 파일 용량, 해상도가 목록에 표시된다. | `포스터`를 `64 KB`, `1920x1080`으로 등록하니 세 정보가 모두 표시됐다. |
| 잘못된 메뉴 입력 | 안내를 출력하고 메뉴로 돌아간다. | `abc`에는 숫자 입력 안내가, `9`에는 1~5번 선택 안내가 출력됐다. 두 경우 모두 메뉴로 돌아갔다. |
| 잘못된 자산 정보 입력 | 이름이 비었거나 중복되거나, 용량이 숫자가 아니거나 0 이하이면 등록을 중단한다. | 공백 이름, 중복 이름, 용량 `abc`·`0`·`-1`을 각각 입력했을 때 안내가 출력되고 등록되지 않았다. |
| 최대 등록 개수 | 100개까지 등록되고 101번째 등록은 거절된다. | 100개가 등록됐고, 101번째 시도에는 최대 등록 개수 안내가 출력됐다. |
| 파일 저장·불러오기 및 재실행 | 저장한 자산을 메뉴에서 불러오거나 재실행했을 때 다시 조회할 수 있다. | 3번으로 저장하고 4번으로 불러왔을 때 저장한 자산이 표시됐다. 종료 후 재실행했을 때 빈 해상도를 포함한 자산 정보가 복원됐다. |
| 종료 시 파일 저장 실패 | 저장 실패를 안내하고 메뉴로 돌아간다. | 파일에 쓸 수 없는 상태에서 5번을 선택하니 메뉴로 돌아왔다. 다시 저장할 수 있게 한 뒤 5번을 선택하니 종료됐다. |
| 이름에 쉼표가 포함된 자산을 저장한 뒤 재실행 | 이름 전체를 유지하며 목록을 불러온다. | `사진,원본`은 저장됐지만 재실행할 때 불러오기 중 숫자 변환 오류가 발생했다. |

## 04 · 개발 과정과 회고

### 주요 개발 과정

1. `Asset`에 이름과 파일 용량 필드, 생성자, 조회 메서드, 정보를 출력하는 `showInfo()`를 작성했다.
2. `ImageAsset`이 `Asset`을 상속받도록 하고, 해상도를 저장한 뒤 `showInfo()`에서 이름·용량과 함께 출력하도록 재정의했다.
3. `AssetManager`에 반복 메뉴를 만들고, 이미지 객체를 배열에 등록하거나 전체 목록을 조회하는 기능을 작성했다.
4. 등록한 정보를 `asset.txt`에 저장하고, 메뉴에서 불러오거나 프로그램을 다시 실행할 때 복원하도록 했다.
5. 잘못된 메뉴 번호, 빈 이름과 중복 이름, 숫자가 아니거나 0 이하인 용량, 100개 등록 한도를 처리했다. 빈 해상도의 저장·불러오기와 저장 실패 후 메뉴 복귀도 실행해서 확인했다.

### 문제 해결

- **잘못된 메뉴 번호 처리** — 메뉴에 문자를 입력하면 숫자로 바꾸는 과정에서 예외가 발생했다. `try-catch`로 안내 메시지를 출력하고 메뉴로 돌아가도록 했다. 숫자로 바뀌더라도 1~5번에 해당하지 않으면 `switch`의 `default`에서 안내하도록 했다.
- **저장에 성공했을 때 종료** — `switch` 안의 `break`는 메뉴 반복문을 종료하지 않는다. `saveToFile()`이 저장 성공 여부를 반환하게 하고, 성공한 경우에만 `main()`에서 `return`하도록 했다.
- **빈 해상도를 저장한 뒤 불러오기** — 해상도가 비어 있으면 저장한 줄이 쉼표로 끝난다. `split(",")`은 마지막 빈 값을 버려서 불러올 때 오류가 났다. `split(",", -1)`로 바꿔 빈 해상도도 다시 불러올 수 있게 했다.

### 배운 점 및 개선할 점

- **배운 점**
  - `super(name, fileSize)`로 부모 생성자에 이름과 용량을 전달하고, `super.showInfo()`로 부모의 출력 기능을 사용한 뒤 해상도를 추가로 출력할 수 있다는 것을 배웠다.
  - 객체를 배열에 보관할 때 배열의 길이는 저장 가능한 최대 개수이고, `count`는 실제로 등록된 개수라는 차이를 이해했다.
  - 빈 해상도를 저장하고 프로그램을 다시 실행해 보면서, 파일에 쓴 값이 그대로 돌아오는지까지 확인해야 한다는 점을 배웠다.
- **개선할 점**
  - 해상도가 `1920x1080` 같은 형식인지 등록할 때 확인하고, 형식이 맞지 않으면 안내하고 싶다.
  - 이름에 쉼표가 들어가도 파일을 불러올 때 이름이 나뉘지 않도록 저장 방식을 개선하고 싶다.
  - 이름으로 자산을 검색하는 기능을 추가하고 싶다.

### Git 커밋 수 및 이력 링크

- **Git 커밋 수** · 12월 10일까지 23회 / 12월 13일 이미지 수정 전 33회
- **커밋 이력:** [GitHub 커밋 이력 확인](https://github.com/kimhyeji427-a11y/java-term-project/commits/main/)

### 참고 자료 및 문서 작성 시 AI 활용 범위

- **참고 자료**
  - 상속과 메서드 오버라이딩 · [객체 지향 프로그래밍이란?](https://onlyfor-me-blog.tistory.com/367)
  - `Scanner` 입력과 숫자 변환 예외 처리 · [8_2. 학생 관리 시스템 실습 문제](https://bhher.tistory.com/54?category=1205774)
  - 반복 메뉴와 `switch`를 사용한 메뉴 선택 · [8_3. 도서 관리시스템](https://bhher.tistory.com/60)
  - 배열을 사용한 등록·조회와 `default`를 사용한 메뉴 범위 검사 · [0310 JAVA - 배열 예제(학생 관리 프로그램)](https://jiwon38.tistory.com/15)
  - `Integer.parseInt()`와 숫자 입력 예외 처리 · [JSON 백엔드 자바 6회차](https://jih3508.tistory.com/147)
  - 텍스트 파일에 데이터를 쓰고 읽는 방법 · [[java] 파일 읽고,쓰기 사용법](https://jink1982.tistory.com/189)
  - `BufferedWriter`로 저장하고 `BufferedReader.readLine()`으로 읽는 방법 · [[JAVA] 버퍼란? BufferedReader/Writer란? + 예제](https://onlyfor-me-blog.tistory.com/368)
  - 배열의 데이터를 순회하며 파일에 저장하는 예제 · [파일·함수·배열을 파일에 저장하기](https://weiqing.tistory.com/116)
  - `File.exists()`를 사용한 저장 파일 확인 · [파일 Class](https://weiqing.tistory.com/113)
  - 쉼표로 구분된 파일 내용을 `split()`으로 나누고 객체로 복원하는 예제 · [[JAVA] 학생정보 출력 프로그램](https://0206cho.tistory.com/99)
  - `ImageAsset`의 부모 생성자 호출과 메서드 재정의 · [[JAVA] 오버라이딩(overriding)과 슈퍼(super)](https://dev-story93.tistory.com/32)
  - `ImageAsset[]`처럼 객체를 배열에 저장하고 `for`문으로 조회하기 · [[JAVA] 배열과 클래스의 관계](https://coding-ha-da.tistory.com/28)
  - `while (true)`와 `switch`로 메뉴를 반복하고 `default`로 잘못된 번호 처리하기 · [Java 기초 6 - 메서드](https://eleunadeu.tistory.com/20)
  - `saveToFile()`과 `loadFromFile()`처럼 배열을 텍스트 파일에 저장하고 한 줄씩 읽기 · [파일·함수·배열 파일 완성판](https://weiqing.tistory.com/123)
  - `split()`에 `-1`을 전달해 해상도가 빈 값이어도 마지막 필드 유지하기 · [[JAVA] split() 메서드 정복하기](https://geniusjun4663.tistory.com/45)
- **AI 활용 범위:** ChatGPT를 활용하여 프로젝트의 기능 범위, 운영 규칙, 클래스별 역할과 보고서 초안을 정리했다. 코드는 직접 작성했고, 동작 확인과 회고는 실제 개발 결과를 바탕으로 작성했다.
