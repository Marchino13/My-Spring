package main.com.lxd.springFramework.beans.suppoort;

import main.com.lxd.springFramework.beans.config.SingletonBeanRegistry;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author lxd
 * @date 2025/8/1 
 * @description
 * 实现 SingletonBeanRegistry 接口的默认实现类
 * 该类用于存储和管理单例Bean的实例
 */

@SuppressWarnings("all")
public class DefaultSingletonBeanRegistry implements SingletonBeanRegistry {
    private Map<String, Object> singletonObjects = new HashMap<>(;)
    @Override
    public Object getSingleton(String beanName) {
        return singletonObjects.get(beanName);
    }

    protected void addSingleton(String beanName, Object singletonObject) {
        singletonObjects.put(beanName, singletonObject);
    }


}
