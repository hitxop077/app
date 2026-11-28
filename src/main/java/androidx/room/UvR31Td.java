package androidx.room;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td implements O0DWnU {
    private final String identityHash;
    private final String legacyIdentityHash;
    private final int version;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10, String str) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }
    }

    public UvR31Td(int i10, String identityHash, String legacyIdentityHash) {
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyIdentityHash, "legacyIdentityHash");
        this.version = i10;
        this.identityHash = identityHash;
        this.legacyIdentityHash = legacyIdentityHash;
    }

    public abstract void createAllTables(subv8.AAnYcst aAnYcst);

    public abstract void dropAllTables(subv8.AAnYcst aAnYcst);

    public final String getIdentityHash() {
        return this.identityHash;
    }

    public final String getLegacyIdentityHash() {
        return this.legacyIdentityHash;
    }

    public final int getVersion() {
        return this.version;
    }

    public abstract void onCreate(subv8.AAnYcst aAnYcst);

    public abstract void onOpen(subv8.AAnYcst aAnYcst);

    public abstract void onPostMigrate(subv8.AAnYcst aAnYcst);

    public abstract void onPreMigrate(subv8.AAnYcst aAnYcst);

    public abstract MY3jR onValidateSchema(subv8.AAnYcst aAnYcst);
}
