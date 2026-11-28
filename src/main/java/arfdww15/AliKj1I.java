package arfdww15;

import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I implements NUIvmoc {
    @Override // arfdww15.NUIvmoc
    public final boolean eszJ2B0a(Object obj, File file, File file2) {
        try {
            return !((Boolean) I1KGSb0S.osx7Pl0E(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }
}
