package dagger.hilt.android;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Target({ElementType.TYPE})
public @interface AndroidEntryPoint {
    Class<?> value() default Void.class;
}
