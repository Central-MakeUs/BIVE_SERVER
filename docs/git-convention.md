# Git 컨벤션

## 브랜치 이름 (Branch Naming)

- 작업 브랜치는 `<type>/<topic>` 형식으로 만든다. `type`에는 아래 커밋 접두사와 같은 분류를 사용한다.
- `topic`은 영문 소문자와 숫자로 쓰고 단어는 하이픈으로 연결한다. 예시는 `feat/social-login`, `fix/refresh-token-rotation`, `docs/git-convention`이다.

## 커밋 메시지 규칙 (Commit Message Rules)

- 하나의 커밋에 하나의 변경 의도를 담는다. 그 의도에 필요한 파일만 스테이징한다.
- 커밋 직전에 `git diff --cached`로 포함 파일과 내용을 확인한다.

커밋 메시지의 제목, 본문, Lore 트레일러 값은 영어로 작성한다. 첫 줄은 `<type>: <change summary>` 형식으로 쓰고, 접두사 뒤에 실제로 수행한 작업과 변경 대상을 한 줄로 적는다. 변경 이유, 제약, 접근 방식은 필요한 경우 Lore 본문에 남긴다. 제목이나 본문과 Lore 트레일러 사이에는 빈 줄을 둔다.

| 트레일러 | 기록할 내용 |
| --- | --- |
| `Constraint:` | 결정에 영향을 준 외부 제약 |
| `Rejected:` | 다시 검토할 필요가 없는 대안과 기각 이유. `<대안> \| <이유>` 형식 |
| `Confidence:` | 결정에 대한 확신도. `low`, `medium`, `high` 중 하나 |
| `Scope-risk:` | 변경 영향 범위. `narrow`, `moderate`, `broad` 중 하나 |
| `Directive:` | 후속 변경에서 지켜야 할 주의사항 |
| `Tested:` | 실제로 수행한 검증과 결과 |
| `Not-tested:` | 확인하지 못한 검증 범위 |

결정 맥락을 전달하는 트레일러만 사용한다.

```text
build: Initialize the Spring Boot project and configure dependencies

Confidence: high
Scope-risk: narrow
Tested: ./gradlew build and module boundary verification
Not-tested: Live PostgreSQL and Redis connectivity
```

## 커밋 메시지 접두사 (Commit Message Prefixes)

| 접두사 | 사용 기준 |
| --- | --- |
| `feat` | 기능 또는 API 동작 추가 |
| `fix` | 결함 수정 |
| `refactor` | 기존 동작을 유지하는 내부 구조 개선 |
| `docs` | 문서 또는 명세 변경 |
| `test` | 테스트 추가 또는 변경 |
| `build` | 빌드 설정, 의존성 또는 도구 체인 변경 |
| `ci` | CI 워크플로 변경 |
| `chore` | 기타 저장소 관리 작업 |

## PR 제목 (Pull Request Title)

- PR 제목은 영어로 작성하며 `<type>: <change summary>` 형식을 사용한다. `type`은 위 표의 커밋 메시지 접두사 중 하나를 쓰고, 제목에는 해당 PR에서 수행한 주요 작업과 대상을 적는다.
- 예시 `build: Initialize the Spring Boot project and configure dependencies`, `docs: Add draft agent guidelines and workflow templates`
- PR 본문은 [PR 템플릿](../templates/pull-request-template.md)을 사용한다.

### 후속 작업에 필요한 맥락

PR을 읽는 사람이 변경 목적과 완료 조건을 파악하고, 다음 변경의 시작점과 유지할 계약을 찾을 수 있게 작성한다. 주요 결정에는 판단을 좌우한 제약을 적고, 관련 명세·코드·선행 PR은 필요한 구역이나 진입점으로 연결한다. 검증에는 실행한 커밋과 재현 방법을 기록하고 자체 검증 결과와 리뷰 승인을 구분한다.

## Stacked PR

BIVE 서버는 서로 의존하는 변경을 여러 PR로 나눌 때 Stacked PR을 사용한다.

- 독립 PR과 스택의 첫 PR은 `main`을 대상으로 연다.
- 후속 PR은 바로 앞 PR의 작업 브랜치에서 분기하고, 그 브랜치를 대상으로 연다. 선행 PR을 리뷰어가 바로 열 수 있도록 본문의 변경 범위에 `선행 PR: #123`처럼 링크를 추가한다.
- 스택은 선행 PR부터 병합한다. 선행 PR이 병합되면 후속 PR의 브랜치와 대상을 새 기준에 맞추고, diff에 현재 PR의 변경만 포함되는지 확인한다.
