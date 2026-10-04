package com.dydko.models.reflection;

public class ModelFactory extends BaseModel {

    public BaseModel createModel(String modelName) {
        try {
            Class<?> clazz = Class.forName("com.dydko.models.reflection." + modelName);
            Object object = clazz.getDeclaredConstructor()
                    .newInstance();
            return (BaseModel) object;
        } catch (Exception e) {
            throw new RuntimeException(
                    "Cannot create model: " + modelName, e);
        }
    }
}
