@import org.kaplan.courses.springconferencedemo.security.CurrentRequest
!{var token = CurrentRequest.csrf();}
@if(token != null)<input type="hidden" name="${token.getParameterName()}" value="${token.getToken()}">@endif