$(document).ready(function(){
	//tab btn
	$( ".tab_wrap" ).tabs();

	//tab faq
	/*
	$(".con_wrap .tab_tit").each(function(){
		$(this).click(function(){
			if($(this).next('.tab_con').is(':visible')){
				$(this).next('.tab_con').slideUp("fast");
				$(this).removeClass('on');

			} else{
				$(this).next('.tab_con').slideDown("fast");
				$(this).addClass('on');
			}
		})
	});
	*/
	
	$(".tab_img").each(function(){
		
		$(this).click(function(){
			
			
			
			var tab_tit = $(this).parent().siblings('.tab_tit');
			var tab_img = $(this).find('img');
			
			if(tab_tit.next('.tab_con').is(':visible')){
				$(this).attr('aria-expanded', 'false');
				tab_img.attr('alt', '열기');
				tab_img.attr('src', 'main/images/main/tab_off.png');
				tab_tit.next('.tab_con').slideUp("fast");
				tab_tit.removeClass('on');
				

			} else{
				$(this).attr('aria-expanded', 'true');
				tab_img.attr('alt', '닫기');
				tab_img.attr('src', 'main/images/main/tab_on.png');
				tab_tit.next('.tab_con').slideDown("fast");
				tab_tit.addClass('on');
				
			}			
		})	
	});

	//popup
	$('.popup_btn').click(function(){
		$('.popup_wrap').css("display","none");
		$(this).parent().next().css("display","block");
	});
	$('.close_btn').click(function(){
		$('.popup_wrap').css("display","none");
	});
});