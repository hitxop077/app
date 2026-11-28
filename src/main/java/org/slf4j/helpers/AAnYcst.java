package org.slf4j.helpers;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements lu.RFQ3AA8 {
    public final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public final InheritableThreadLocal aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends InheritableThreadLocal {
        public MY3jR() {
        }

        @Override // java.lang.InheritableThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Map childValue(Map map) {
            if (map == null) {
                return null;
            }
            return new HashMap(map);
        }
    }
}
