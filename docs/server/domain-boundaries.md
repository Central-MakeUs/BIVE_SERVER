# Spring Modulith 모듈 경계

## 패키지 배치

`src/main/java/com/centralmakeus/bive` 바로 아래에 도메인별 패키지를 둔다. 현재 도메인 모듈은 `auth`다.

| 패키지 | 역할 |
| --- | --- |
| `<domain>` | 모듈 루트. `package-info.java`에 `@ApplicationModule`을 선언한다. |
| `<domain>.api` | 다른 모듈이 호출하는 서비스와 계약 타입. 공개할 패키지에 `@NamedInterface("api")`를 선언한다. |
| `<domain>.internal` | 모듈의 구현. 단일 도메인에서 끝나는 HTTP 진입점, 서비스, 엔티티, 저장소를 여기에 둔다. |
| `application` | 여러 도메인의 공개 API를 조합하는 유즈케이스와 해당 HTTP 진입점. 첫 조합 흐름이 생길 때 만든다. |
| `common` | 여러 모듈에서 실제로 쓰는 도메인 독립 코드. 공통 사용처가 생길 때 만든다. |

모듈은 기본 closed 상태를 사용한다. 모듈 루트에 공개 타입을 추가하면 다른 모듈에 노출될 수 있으므로 공개 계약은 named interface에 둔다. 공개 계약에는 HTTP DTO와 영속성 엔티티를 노출하지 않는다.

## 의존 방향

- `application` → 실제 사용하는 `<domain>::api` 및 `common`
- 도메인 → `common`
- `common` → BIVE 내부 모듈 의존 없음

도메인 사이의 호출은 `application`에서 조합한다. 단일 도메인에서 끝나는 흐름은 도메인 내부에 두고, 조합할 책임이 생길 때 유즈케이스를 추가한다. 다른 도메인의 내부 타입·저장소·테이블에 직접 접근하지 않는다.

`@ApplicationModule(allowedDependencies = …)`에는 실제 사용하는 모듈만 명시한다. 의존할 모듈이 없으면 `allowedDependencies = {}`로 선언한다. 공개 계약에 의존할 때는 `auth::api`처럼 named interface로 범위를 지정한다.
