package com.airbnb.lottie.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VVpVRy {
        public final String eszJ2B0a;

        public /* synthetic */ AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public static String aXYSYCVY(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            return jsonString;
        }

        public static boolean eLbhX59K(String str, Object obj) {
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(str, ((AAnYcst) obj).osx7Pl0E());
        }

        public static final /* synthetic */ AAnYcst eszJ2B0a(String str) {
            return new AAnYcst(str);
        }

        public static String ivfTYNl(String str) {
            return "JsonString(jsonString=" + str + ")";
        }

        public static int zDWsfFRp(String str) {
            return str.hashCode();
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public final /* synthetic */ String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return ivfTYNl(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements VVpVRy {
        public final String eszJ2B0a;

        public /* synthetic */ LNd998w(String str) {
            this.eszJ2B0a = str;
        }

        public static String aXYSYCVY(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        public static boolean eLbhX59K(String str, Object obj) {
            return (obj instanceof LNd998w) && Intrinsics.areEqual(str, ((LNd998w) obj).osx7Pl0E());
        }

        public static final /* synthetic */ LNd998w eszJ2B0a(String str) {
            return new LNd998w(str);
        }

        public static String ivfTYNl(String str) {
            return "Url(url=" + str + ")";
        }

        public static int zDWsfFRp(String str) {
            return str.hashCode();
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public final /* synthetic */ String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return ivfTYNl(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VVpVRy {
        public final String eszJ2B0a;

        public /* synthetic */ MY3jR(String str) {
            this.eszJ2B0a = str;
        }

        public static String aXYSYCVY(String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            return assetName;
        }

        public static boolean eLbhX59K(String str, Object obj) {
            return (obj instanceof MY3jR) && Intrinsics.areEqual(str, ((MY3jR) obj).osx7Pl0E());
        }

        public static final /* synthetic */ MY3jR eszJ2B0a(String str) {
            return new MY3jR(str);
        }

        public static String ivfTYNl(String str) {
            return "Asset(assetName=" + str + ")";
        }

        public static int zDWsfFRp(String str) {
            return str.hashCode();
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public final /* synthetic */ String osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return ivfTYNl(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VVpVRy {
        public final int eszJ2B0a;

        public /* synthetic */ RFQ3AA8(int i10) {
            this.eszJ2B0a = i10;
        }

        public static boolean eLbhX59K(int i10, Object obj) {
            return (obj instanceof RFQ3AA8) && i10 == ((RFQ3AA8) obj).osx7Pl0E();
        }

        public static final /* synthetic */ RFQ3AA8 eszJ2B0a(int i10) {
            return new RFQ3AA8(i10);
        }

        public static String ivfTYNl(int i10) {
            return "RawRes(resId=" + i10 + ")";
        }

        public static int zDWsfFRp(int i10) {
            return Integer.hashCode(i10);
        }

        public boolean equals(Object obj) {
            return eLbhX59K(this.eszJ2B0a, obj);
        }

        public int hashCode() {
            return zDWsfFRp(this.eszJ2B0a);
        }

        public final /* synthetic */ int osx7Pl0E() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return ivfTYNl(this.eszJ2B0a);
        }

        public static int aXYSYCVY(int i10) {
            return i10;
        }
    }
}
