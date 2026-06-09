<%@ page contentType="text/html; charset=utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%
 /**
  * @Class Name : EgovLoginUsr.jsp
  * @Description : Login 인증 화면
  * @Modification Information
  * 
  * @수정일               수정자            수정내용
  *  ----------   --------   ---------------------------
  *  2009.03.03   박지욱            최초 생성
  *  2011.09.25   서준식            사용자 관리 패키지가 미포함 되었을때에 회원가입 오류 메시지 표시
  *  2011.10.27   서준식            사용자 입력 탭 순서 변경
  *  2017.07.21   장동한            로그인인증제한 작업
  *  2019.12.11   신용호            KISA 보안약점 조치 (크로스사이트 스크립트)
  *  2020.06.23   신용호            세션만료시간 보여주기
  *  2021.05.30   정진오            디지털원패스 로그인 추가
  *
  *  @author 공통서비스 개발팀 박지욱
  *  @since 2009.03.03
  *  @version 1.0
  *  @see
  *
  *  Copyright (C) 2009 by MOPAS  All right reserved.
  */
%>

<!DOCTYPE html>
<html>
<head>
<title><spring:message code="comUatUia.title" /></title><!-- 로그인 -->
<meta http-equiv="content-type" content="text/html; charset=utf-8">
<link type="text/css" rel="stylesheet" href="<c:url value='/css/main/layout.css?v=20241030' />">
<link type="text/css" rel="stylesheet" href="<c:url value='/css/main/reset.css' />">
	<script src="/js/main_js/jquery-1.12.4.js"></script>
	<script src="/js/main_js/jquery-ui.js"></script>
	<script src="/js/main_js/common.js"></script>
<script type="text/javaScript">

</script>
</head>
<body>
<form name="form1" method="post">
	<input type="hidden" name="test" id="test" value="" />
	<input type="hidden" name="cuinfo" id="cuinfo" value="" />
	<input type="hidden" name="duinfo" id="duinfo" value="" />
</form>
<form name="form_chk" method="post">
	<input type="hidden" name="m" value="checkplusSerivce" />
	<input type="hidden" name="EncodeData" value="{{sEncData}}" />
	<input type="hidden" name="param_r1" value="" />
	<input type="hidden" name="param_r2" value="" />
	<input type="hidden" name="param_r3" value="" />
</form>

<form name="form_ipin" method="post">
	<input type="hidden" name="m" value="pubmain">
	<input type="hidden" name="enc_data" value="{{sEncData2}}" >
	<input type="hidden" name="param_r1" value="">
	<input type="hidden" name="param_r2" value="">
	<input type="hidden" name="param_r3" value="">

</form>



<form name="vnoform" method="post">
	<input type="hidden" name="enc_data">
	<input type="hidden" name="param_r1" value="">
	<input type="hidden" name="param_r2" value="">
	<input type="hidden" name="param_r3" value="">
</form>

<div id="wrap">
	<!-- skip menu -->
	<div id="skipNavi_box">
		<a class="skipNavi" title="본문내용 바로가기" href="#container">본문내용 바로가기</a>
	</div>
	<!-- //skip menu -->

	<!-- header -->
	<div id="header">
		<div class="header_wrap">
			<h1><a href="https://isms-p.or.kr" title="메인페이지로 이동 새창 열림" target="_blank"><img src="/main/images/common/logo.png" alt="KISA 정보보호 관리체계 Korea Internet & Security Agency" /></a></h1>
		</div>
	</div>
	<!-- //header -->

	<!-- title -->
	<div class="title_wrap">
		<h2>온라인학습</h2>
	</div>
	<!-- //title -->

	<div id="container">
		<div class="certification">
			<ul>
				<li class="certification01"><a href="javascript:fnPopup();" title="휴대폰인증 새창열림">휴대폰<br />본인인증</a></li>
				<li class="certification02"><a href="javascript:fnPopup2();" title="아이핀인증 새창열림">I-PIN<br />본인인증</a></li>
			</ul>
		</div>
	</div>

	<!-- footer -->
	<div id="footer">
		<div class="footer_wrap">
			<ul class="footer_menu">
				<li><a href="https://isms-p.or.kr/ntcn/pvcp/selectGnrlPvcpDetail.do" target="_blank">개인정보처리방침</a></li>
				<!--<li class="m_hidden"><a href="javascript:void(0);" onclick="javascript:fncNewWin();" target="_blank">이메일 무단수집 거부</a></li>-->
				<li class="m_hidden"><a href="https://www.kisa.or.kr/60701" target="_blank">찾아오시는 길</a></li>
				<li class="m_hidden"><a href="https://www.kisa.or.kr/702" target="_blank">RSS</a></li>
				<li class="m_hidden" style="color:#fff;"><a href="https://www.kisa.or.kr/303" target="_blank">해킹&middot;스팸개인정보침해 신고는 118</a></li>
			</ul>
			<div id="webLogoPC" class="webLogo pc_ver">
					<span>
						<a title="pdf 파일보기" href="/main/images/logo/250108_wa_pdf.pdf" target="_blank">
							<img class="webLogoImg" alt="(사)한국장애인단체총연합회 한국웹접근성인증평가원 웹 접근성 우수사이트 인증마크(WA인증마크)" src="/main/images/logo/250108_wa_Logo.png" />
						</a>
					</span>
			</div>
			<div id="webLogoM" class="webLogoM t_ver">
					<span>
						<a title="pdf 파일보기" href="/main/images/logo/250108_wa_pdf.pdf" target="_blank">
							<img class="webLogoImgM" alt="(사)한국장애인단체총연합회 한국웹접근성인증평가원 웹 접근성 우수사이트 인증마크(WA인증마크)" src="/main/images/logo/250108_wa_Logo.png" />
						</a>
					</span>
			</div>
			<address>
				<p><strong>[나주본원]</strong> (58324) 전라남도 나주시 진흥길 9 한국인터넷진흥원&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;TEL : 1544-5118</p>
				<p><strong>[서울청사]</strong> (05717) 서울시 송파구 중대로 135 (가락동) IT벤처타워&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;TEL : 02)405-5118</p>
				<p><strong>[해킹 &middot; 스팸개인정보침해 신고]</strong>&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&nbsp;TEL : 118</p>
				<p>Copyright&copy; 2017 KISA., All rights reserved.</p>
			</address>
		</div>
	</div>
	<!-- //footer -->
</div>
</body>
</html>
