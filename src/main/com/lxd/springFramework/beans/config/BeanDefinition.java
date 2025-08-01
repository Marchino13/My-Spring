package main.com.lxd.springFramework.beans.config;

/**
 *
 * @author lxd
 * @date 2025/8/1 
 * @description
 * 这是一个简单的Bean定义类，用于存储Bean实例。
 * 将bean定义为Class类， 将实例化交给容器进行，不需要用户自己实例化。
 */
public class BeanDefinition {
    public BeanDefinition(Class bean) {
        this.bean = bean;
    }

    private Class bean;

    public Class getBean() {
        return bean;
    }

    public void setBean(Class bean) {
        this.bean = bean;
    }
}
