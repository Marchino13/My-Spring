package main.com.lxd.springFramework.beans.suppoort;

import main.com.lxd.springFramework.beans.BeanFactory;
import main.com.lxd.springFramework.beans.config.BeanDefinition;

/**
 *
 * @author lxd
 * @date 2025/8/1 
 * @description 抽象类定义模板方法
 *
 */

public abstract class AbstractBeanFactory extends DefaultSingletonBeanRegistry implements BeanFactory {
    @Override
    public Object getBean(String name) {
        Object bean = getSingleton(name);
        if (bean != null){
            return bean;
        }
        BeanDefinition beanDefinition = getBeanDefinition(name);
        return createBean(name, beanDefinition);
    }
    protected abstract BeanDefinition getBeanDefinition(String beanName);

    protected abstract Object createBean(String beanName, BeanDefinition beanDefinition);
}
