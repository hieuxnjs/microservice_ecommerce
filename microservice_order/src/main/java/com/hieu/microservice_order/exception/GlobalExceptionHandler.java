package com.hieu.microservice_order.exception;

import com.hieu.microservice_order.dto.respone.BaseRespone;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Loi nghiep vu
    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<BaseRespone<Void>> handleApp(ApplicationException ex) {
        ErrorCode ec = ex.getErrorCode();
        return ResponseEntity.status(ec.getStatus())
                .body(BaseRespone.error(ec.name(), ec.getMessage(), null));
    }

    // loi validate
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseRespone<List<FieldErrorRes>>> handleValidation(MethodArgumentNotValidException ex) {
        List<FieldErrorRes> details = ex.getBindingResult().getFieldErrors().stream()
                .map(f -> new FieldErrorRes(f.getField(), String.valueOf(f.getDefaultMessage())))
                .toList();
        return ResponseEntity.badRequest()
                .body(BaseRespone.error(ErrorCode.VALIDATION_ERROR.name(),
                        ErrorCode.VALIDATION_ERROR.getMessage(), details));
    }

    // json sai cu phap
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<BaseRespone<Void>> handleUnreadable(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest()
                .body(BaseRespone.error(ErrorCode.INVALID_REQUEST.name(),
                        ErrorCode.INVALID_REQUEST.getMessage(), null));
    }

    // sai tham so url
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<BaseRespone<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest()
                .body(BaseRespone.error(ErrorCode.INVALID_REQUEST.name(),
                        "Tham số '" + ex.getName() + "' không hợp lệ", null));
    }

    // xu ly loi con lai
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseRespone<Void>> handleOther(Exception ex) {
        log.error("Unexpected error", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(BaseRespone.error(ErrorCode.INTERNAL_ERROR.name(),
                        ErrorCode.INTERNAL_ERROR.getMessage(), null));
    }

    // thiếu header
    @ExceptionHandler(MissingRequestHeaderException.class)
    public ResponseEntity<BaseRespone<Void>> handleMissingHeader(MissingRequestHeaderException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(BaseRespone.error(ErrorCode.UNAUTHORIZED.name(), ErrorCode.UNAUTHORIZED.getMessage(), null));
    }

    // hai request cùng sửa một đơn
    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<BaseRespone<Void>> handleLock(ObjectOptimisticLockingFailureException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(BaseRespone.error(ErrorCode.ORDER_CONCURRENT_UPDATE.name(),
                        ErrorCode.ORDER_CONCURRENT_UPDATE.getMessage(), null));
    }
}
