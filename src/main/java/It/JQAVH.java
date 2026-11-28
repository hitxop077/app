package It;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class JQAVH {
    public String aXYSYCVY;
    public ArrayList eLbhX59K;
    public int eszJ2B0a;
    public Rt.AAnYcst ivfTYNl;
    public String zDWsfFRp;

    public JQAVH(Rt.AAnYcst aAnYcst) {
        this.ivfTYNl = aAnYcst;
    }

    public String toString() {
        return "MqttDisconnectResponse [returnCode=" + this.eszJ2B0a + ", reasonString=" + this.aXYSYCVY + ", userProperties=" + this.eLbhX59K + ", serverReference=" + this.zDWsfFRp + ", exception=" + this.ivfTYNl + "]";
    }

    public JQAVH(int i10, String str, ArrayList arrayList, String str2) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = arrayList;
        this.zDWsfFRp = str2;
    }
}
