package com.paytm.notification.carousel;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();

    public final void aXYSYCVY(int i10) {
        aXYSYCVY.put(Integer.valueOf(i10), Boolean.FALSE);
    }

    public final void eLbhX59K(int i10) {
        aXYSYCVY.put(Integer.valueOf(i10), Boolean.TRUE);
    }

    public final boolean eszJ2B0a(int i10) {
        Object orDefault = aXYSYCVY.getOrDefault(Integer.valueOf(i10), Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        return ((Boolean) orDefault).booleanValue();
    }
}
