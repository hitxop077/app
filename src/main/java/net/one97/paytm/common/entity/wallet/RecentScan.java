package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class RecentScan implements IJRDataModel {
    public static final int TYPE_DEEPLINK = 3;
    public static final int TYPE_PAY = 1;
    public static final int TYPE_UTS = 2;

    @SerializedName("machineIntelligent")
    private MachineIntelligentRecent machineIntelligent = new MachineIntelligentRecent();

    @SerializedName("name")
    private String name;

    @SerializedName(SFMiYa.SP_SCAN_RESULT)
    private String scanResult;

    @SerializedName("timestamp")
    private long timestamp;

    @SerializedName("type")
    private int type;

    @SerializedName("uniqKey")
    private String uniqKey;

    @SerializedName("vpa")
    private String vpa;

    public MachineIntelligentRecent getMachineIntelligent() {
        return this.machineIntelligent;
    }

    public String getName() {
        return this.name;
    }

    public String getScanResult() {
        return this.scanResult;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getType() {
        return this.type;
    }

    public String getUniqKey() {
        return this.uniqKey;
    }

    public String getVpa() {
        return this.vpa;
    }

    public void setMachineIntelligent(MachineIntelligentRecent machineIntelligentRecent) {
        this.machineIntelligent = machineIntelligentRecent;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setScanResult(String str) {
        this.scanResult = str;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }

    public void setType(int i10) {
        this.type = i10;
    }

    public void setUniqKey(String str) {
        this.uniqKey = str;
    }

    public void setVpa(String str) {
        this.vpa = str;
    }
}
