package main.com.lxd.springFramework.beans.config;

/**
 *
 * @author lxd
 * @date 2025/8/1 
 * @description
 * 定义单例Bean注册表的接口
 * 该接口核心职责是提供获取单例Bean的方法。而不是提供注册单例Bean的方法，注册单例与业务相关，如果这里定义了会限制业务灵活性
 */
public interface SingletonBeanRegistry {
    Object getSingleton(String beanName);
}
