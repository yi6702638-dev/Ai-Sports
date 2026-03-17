package com.qf.annotation;

import java.lang.annotation.*;

/**
 * 忽略token验证
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface IgnoreAuth {
}
