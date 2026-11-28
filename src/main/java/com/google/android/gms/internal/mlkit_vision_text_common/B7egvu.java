package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class B7egvu extends AbstractMap {
    public transient Set njNibPNp;
    public transient Collection vo5p9AUA;

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.njNibPNp;
        if (set != null) {
            return set;
        }
        Set setEszJ2B0a = eszJ2B0a();
        this.njNibPNp = setEszJ2B0a;
        return setEszJ2B0a;
    }

    public abstract Set eszJ2B0a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.vo5p9AUA;
        if (collection != null) {
            return collection;
        }
        ZnYtB8l znYtB8l = new ZnYtB8l(this);
        this.vo5p9AUA = znYtB8l;
        return znYtB8l;
    }
}
