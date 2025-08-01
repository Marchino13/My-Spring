package main.com.lxd.springFramework.beans;

import main.com.lxd.springFramework.beans.config.BeanDefinition;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author lxd
 * @date 2025/8/1 
 * @description
 * bean注册的时候并不会把实例放到容器中， 只是把类信息放到容器中
 */

@SuppressWarnings("all")
public interface BeanFactory {

//    private Map<String, BeanDefinition> beanDefinitionMap = new ConcurrentHashMap<String, BeanDefinition>();
//
//    public Object getBean(String beanName){
//        return beanDefinitionMap.get(beanName).getBean();
//    }
//
//    public void registerBean(String beanName, BeanDefinition beanDefinition) {
//        beanDefinitionMap.put(beanName, beanDefinition);
//    }

    public Object getBean(String name);
}
