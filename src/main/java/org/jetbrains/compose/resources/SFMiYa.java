package org.jetbrains.compose.resources;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SFMiYa {
    public final Set aXYSYCVY;
    public final String eszJ2B0a;

    public /* synthetic */ SFMiYa(String str, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set);
    }

    public final Set aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.eszJ2B0a, ((SFMiYa) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public SFMiYa(String str, Set set) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = set;
    }
}
