package com.suslikov.labs_fx.features.lab2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import com.suslikov.labs_fx.core.ResultPrinter; // Добавьте этот импорт

public class MethodInvoker {

    public static void invokeAnnotatedMethods(Object target, ResultPrinter resultPrinter) {
        Class<?> clazz = target.getClass();
        Method[] methods = clazz.getDeclaredMethods();

        for (Method method : methods) {
            // Проверяем, что метод аннотирован И является защищённым или приватным
            if (method.isAnnotationPresent(RepeatableMethod.class) &&
                    (Modifier.isProtected(method.getModifiers()) || Modifier.isPrivate(method.getModifiers()))) {

                RepeatableMethod annotation = method.getAnnotation(RepeatableMethod.class);
                int repeatCount = annotation.value();

                // Делаем метод доступным, если он приватный или защищенный
                method.setAccessible(true);

                resultPrinter.println("\nCalling method: " + method.getName() +
                        ", repeat count: " + repeatCount);

                // Вызываем метод указанное количество раз
                for (int i = 0; i < repeatCount; i++) {
                    try {
                        // Создаем параметры по умолчанию на основе типов параметров метода
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        Object[] parameters = createDefaultParameters(parameterTypes);

                        // Вызываем метод
                        Object result = method.invoke(target, parameters);

                        if (result != null) {
                            resultPrinter.println("Returned: " + result);
                        }

                    } catch (IllegalAccessException e) {
                        resultPrinter.println("Error calling method " + method.getName() + ": " +
                                e.getMessage());
                    } catch (IllegalArgumentException e) {
                        resultPrinter.println("Error calling method " + method.getName() + ": " +
                                e.getMessage());
                    } catch (InvocationTargetException e) {
                        resultPrinter.println("Error calling method " + method.getName() + ": " +
                                e.getMessage());
                    }
                }
            }
        }
    }

    private static Object[] createDefaultParameters(Class<?>[] parameterTypes) {
        Object[] parameters = new Object[parameterTypes.length];

        for (int i = 0; i < parameterTypes.length; i++) {
            parameters[i] = getDefaultValue(parameterTypes[i]);
        }

        return parameters;
    }

    private static Object getDefaultValue(Class<?> type) {
        if (type == int.class || type == Integer.class) {
            return 0;
        } else if (type == double.class || type == Double.class) {
            return 0.0;
        } else if (type == boolean.class || type == Boolean.class) {
            return false;
        } else if (type == char.class || type == Character.class) {
            return ' ';
        } else if (type == String.class) {
            return "default";
        } else if (type == long.class || type == Long.class) {
            return 0L;
        } else if (type == float.class || type == Float.class) {
            return 0.0f;
        } else {
            // Для неизвестных типов возвращаем null
            return null;
        }
    }
}