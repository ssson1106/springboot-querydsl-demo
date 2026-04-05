-- ==========================================
-- 1. 부서/그룹 정보 (tb_group_info)
-- ==========================================
INSERT INTO tb_group_info (group_name) VALUES ('개발팀');

INSERT INTO tb_group_info (group_name) VALUES ('운영팀');

INSERT INTO tb_group_info (group_name) VALUES ('영업본부');
-- ==========================================
-- 2. 권한 정보 (tb_auth_group)
-- ==========================================
INSERT INTO tb_auth_group (auth_name) VALUES ('배포_권한');

INSERT INTO tb_auth_group (auth_name) VALUES ('시스템_관리자');

INSERT INTO tb_auth_group (auth_name) VALUES ('매출_조회');
-- ==========================================
-- 3. 그룹-권한 매핑 (tb_group_auth_mapping)
-- ==========================================
-- 개발팀(1) -> 배포_권한(1)
INSERT INTO
    tb_group_auth_mapping (grp_idx, auth_grp_cd)
VALUES (1, 1);
-- 개발팀(1) -> 시스템_관리자(2)
INSERT INTO
    tb_group_auth_mapping (grp_idx, auth_grp_cd)
VALUES (1, 2);
-- 운영팀(2) -> 시스템_관리자(2)
INSERT INTO
    tb_group_auth_mapping (grp_idx, auth_grp_cd)
VALUES (2, 2);
-- 영업본부(3) -> 매출_조회(3)
INSERT INTO
    tb_group_auth_mapping (grp_idx, auth_grp_cd)
VALUES (3, 3);
-- ==========================================
-- 4. 외부 노출용 식별 정보 (tb_ext_exposure_group)
-- (1:1 매핑이므로 tb_group_auth_mapping의 id를 사용)
-- ==========================================
-- 매핑ID 1(개발팀-배포권한)을 외부에 노출할 때
INSERT INTO
    tb_ext_exposure_group (mapping_id, display_name)
VALUES (1, 'R&D Deploy Group');
-- 매핑ID 3(운영팀-시스템관리자)를 외부에 노출할 때
INSERT INTO
    tb_ext_exposure_group (mapping_id, display_name)
VALUES (3, 'Ops Admin Group');