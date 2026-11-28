package com.paytm.sprint.motion;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final MY3jR aXYSYCVY = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends LinkedHashMap {
        public MY3jR() {
            super(16, 0.75f, true);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof String) {
                return containsKey((String) obj);
            }
            return false;
        }

        public /* bridge */ boolean containsValue(com.airbnb.lottie.HicDZW hicDZW) {
            return super.containsValue((Object) hicDZW);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, com.airbnb.lottie.HicDZW>> entrySet() {
            return getEntries();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ com.airbnb.lottie.HicDZW get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        public /* bridge */ Set<Map.Entry<String, com.airbnb.lottie.HicDZW>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public final /* bridge */ com.airbnb.lottie.HicDZW getOrDefault(Object obj, com.airbnb.lottie.HicDZW hicDZW) {
            return !(obj instanceof String) ? hicDZW : getOrDefault((String) obj, hicDZW);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<com.airbnb.lottie.HicDZW> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ com.airbnb.lottie.HicDZW remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, com.airbnb.lottie.HicDZW> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            return size() > 16;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<com.airbnb.lottie.HicDZW> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof com.airbnb.lottie.HicDZW) {
                return containsValue((com.airbnb.lottie.HicDZW) obj);
            }
            return false;
        }

        public /* bridge */ com.airbnb.lottie.HicDZW get(String str) {
            return (com.airbnb.lottie.HicDZW) super.get((Object) str);
        }

        public /* bridge */ com.airbnb.lottie.HicDZW getOrDefault(String str, com.airbnb.lottie.HicDZW hicDZW) {
            return (com.airbnb.lottie.HicDZW) super.getOrDefault((Object) str, hicDZW);
        }

        public /* bridge */ com.airbnb.lottie.HicDZW remove(String str) {
            return (com.airbnb.lottie.HicDZW) super.remove((Object) str);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof String) {
                return get((String) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof String) ? obj2 : getOrDefault((String) obj, (com.airbnb.lottie.HicDZW) obj2);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof String) {
                return remove((String) obj);
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof String) && (obj2 instanceof com.airbnb.lottie.HicDZW)) {
                return remove((String) obj, (com.airbnb.lottie.HicDZW) obj2);
            }
            return false;
        }

        public /* bridge */ boolean remove(String str, com.airbnb.lottie.HicDZW hicDZW) {
            return super.remove((Object) str, (Object) hicDZW);
        }
    }

    public final synchronized void aXYSYCVY(String path, com.airbnb.lottie.HicDZW composition) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(composition, "composition");
        aXYSYCVY.put(path, composition);
    }

    public final synchronized com.airbnb.lottie.HicDZW eszJ2B0a(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return (com.airbnb.lottie.HicDZW) aXYSYCVY.get((Object) path);
    }
}
