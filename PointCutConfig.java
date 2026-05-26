package com.techfun.compass.taxi.zconfig.aop;

import org.aspectj.lang.annotation.Pointcut;

public class PointCutConfig {

	@Pointcut("within(@org.springframework.stereotype.Service *)")
	protected void serviceBean() {
	}

	@Pointcut("within(@org.springframework.stereotype.Repository *)")
	protected void daoBean() {
	}
	
	@Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
	protected void controller() {
	}

	@Pointcut("execution(* com.mutu.spring.rest.zgen.mapper.*.*(..)) || execution(* com.mutu.spring.rest.custommapper.*.*(..))")
	protected void mapper() {
	}

	@Pointcut("execution(public * *(..))")
	protected void publicMethod() {
	}
	
	@Pointcut("publicMethod() && controller()")
	protected void publicMethodInsideController() {
	}

	@Pointcut("publicMethod() && serviceBean()")
	protected void publicMethodInsideServiceBean() {
	}

	@Pointcut("publicMethod() && daoBean()")
	protected void publicMethodInsideDaoBean() {
	}

	@Pointcut("publicMethod() && mapper()")
	protected void publicMethodInsideMapper() {
	}
}
