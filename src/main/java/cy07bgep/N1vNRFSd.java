package cy07bgep;

import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements RFQ3AA8.AAnYcst {
    @Override // cy07bgep.RFQ3AA8.AAnYcst
    public String[] aXYSYCVY() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !XbU7b.eszJ2B0a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // cy07bgep.RFQ3AA8.AAnYcst
    public void eLbhX59K(String str) {
        System.load(str);
    }

    @Override // cy07bgep.RFQ3AA8.AAnYcst
    public String eszJ2B0a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // cy07bgep.RFQ3AA8.AAnYcst
    public String ivfTYNl(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // cy07bgep.RFQ3AA8.AAnYcst
    public void zDWsfFRp(String str) {
        System.loadLibrary(str);
    }
}
