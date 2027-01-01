# BIVE 백엔드 작업 지침

작업을 시작하기 전에 아래 표에서 해당 문서를 읽는다. 여러 영역을 변경하면 관련 문서를 함께 확인한다.

| 작업 | 진입 문서 | 확인할 내용 |
| --- | --- | --- |
| 모듈 추가, 패키지 이동, 모듈 간 호출 | [모듈 경계](docs/server/domain-boundaries.md) | 패키지 배치, 공개 API, 의존 방향 |
| HTTP API, 업무 로직, 트랜잭션 변경 | [계층별 책임](docs/server/backend-layers.md) | 검증 위치, 트랜잭션 소유권, 예외와 로그 |
| Repository, 쿼리, 스키마 변경 | [DB 접근](docs/server/database-access.md) | 조회 전략, 무결성, 잠금, Flyway |
| 테스트 작성과 변경 검증 | [테스트](docs/server/testing.md) | 검증 범위, 테스트 대역, 실행 명령 |
| 브랜치 생성, 변경 스테이징과 커밋 | [Git 컨벤션](docs/git-convention.md) | 브랜치 이름, 커밋 접두사와 Lore 메시지 형식 |
| 기능 명세 작성·갱신 | [기능 명세 템플릿](templates/feature-spec-template.md) | 사용자 결과, 서버 제공 범위, 도메인 정책 |
| 기술 명세 작성·갱신 | [기술 명세 템플릿](templates/technical-spec-template.md) | 서버 인터페이스, 저장소, 정합성, 호출자 연동 계약 |
| PR 작성 | [PR 제목과 Stacked PR 규칙](docs/git-convention.md#pr-제목-pull-request-title) · [PR 템플릿](templates/pull-request-template.md) | 제목 접두사, 선행 PR, 변경 근거와 유지할 계약, 검증 결과 |
| 후속 작업 기록과 이슈 등록 | [GitHub 이슈 템플릿](templates/github-issue-template.md) | 작업 배경, 관련 근거, 완료 조건 |

## 후속 작업은 GitHub 이슈로 관리

- 작업 중 현재 범위 밖의 후속 작업을 발견하거나 사용자가 다음에 할 일을 언급하면, 현재 작업을 이어가면서 후속 작업마다 [GitHub 이슈 템플릿](templates/github-issue-template.md)을 채워 제목과 본문 초안을 작성한다. 확인되지 않은 내용은 미정으로 적는다.
- 등록 전에 `gh issue list --state open --search "<핵심어>"`로 중복을 확인한다. 같은 이슈가 있으면 새 이슈 대신 추가할 댓글을 초안으로 작성한다.
- 등록하기 전에 답변 끝에 이슈 제목과 템플릿을 채운 본문 전체를 보여 주고 사용자에게 등록 승인을 요청한다. 기존 이슈에 추가할 때는 댓글 전문을 보여 주고 게시 승인을 요청한다. 사용자가 승인한 내용만 현재 프로젝트의 GitHub 저장소에 등록하거나 게시한다.
- 등록한 이슈의 제목과 링크를 답변에 남긴다. 등록할 저장소를 확인할 수 없거나 등록에 실패하면 초안과 미등록 이유를 남긴다.
