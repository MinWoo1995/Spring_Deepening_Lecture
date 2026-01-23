package com.example.spring_deepening_filter.user.controller;

import com.example.spring_deepening_filter.common.utils.JwtUtil;
import com.example.spring_deepening_filter.user.model.dto.UserDto;
import com.example.spring_deepening_filter.user.model.request.LoginRequest;
import com.example.spring_deepening_filter.user.model.request.UpdateUserEmailRequest;
import com.example.spring_deepening_filter.user.model.response.LoginResponse;
import com.example.spring_deepening_filter.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
@Slf4j //로그 활성화
public class UserController {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/get")
    //SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
    //필터에서 삽입한 인증 정보안에 정보를 @AuthenticationPrincipal 어노테이션으로 가져올수 있다.
    public String getUserInfo(@AuthenticationPrincipal User user) {
        //String username = (String) request.getAttribute("username");
        log.info(user.getUsername());
        return user.getUsername();
    }


    /*
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        String token = jwtUtil.generateToken(request.getUsername());
        return ResponseEntity.ok(new LoginResponse(token));
    }
     */

    @GetMapping("/validate")
    public ResponseEntity<Boolean> checkValidate(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        String jwt = authorization.substring(7);//토큰 앞에 Bearer를 제외한 나머지 토큰 값만 가져오기
        Boolean validate = jwtUtil.validateToken(jwt);
        return ResponseEntity.ok(validate);
    }

    @GetMapping("/username")
    public ResponseEntity<String> getUsername(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        String jwt = authorization.substring(7);//토큰 앞에 Bearer를 제외한 나머지 토큰 값만 가져오기
        String uername = jwtUtil.extractUsername(jwt);
        return ResponseEntity.ok(uername);
    }

    @PutMapping("/{username}/email")
    public ResponseEntity<String> updateEmail(@PathVariable String username, @RequestBody UpdateUserEmailRequest request) {
        log.info(" 3번 : Interceptor 통과후  controller 로직 수행");
        userService.updateUserEmail(username, request.getEmail());
        log.info(" 7번 : controller 수행 완료");
        return ResponseEntity.ok("수정 완료");
    }

    //이메일을 수정하는것은 본인만 가능하다는 전제로~! 이기능을 인터셉터로 막아주는걸로


    //JPQL을 통한 CRUD 실습
    //JPQL로 데이터 생성은 안함! 생성은 JPA 활용
    //1.조회하기
    //2.수정하기
    //3.삭제하기

    @GetMapping("{username}/jpql")
    public ResponseEntity<UserDto> getUserByUsernameWithJpql(@PathVariable String  username) {
        return ResponseEntity.ok(userService.getUserByUsername(username));

    }
    @PutMapping("/{username}/email/jpql")
    public ResponseEntity<UserDto> updateEmailByjpql(@PathVariable String username, @RequestBody UpdateUserEmailRequest request) {

        userService.updateUserEmailByJpql(username, request.getEmail());

        return ResponseEntity.ok(userService.updateUserEmailByJpql(username,request.getEmail()));
    }

    @DeleteMapping("/{username}/jpql")
    public ResponseEntity<String> deleteUserByjpql(@PathVariable String username) {

        userService.deleteUserByJpql(username);

        return ResponseEntity.ok("삭제 완료");
    }


}
