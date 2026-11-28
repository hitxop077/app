package St;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Lx1jI {
    public String bsO5Vo;
    public String c1pvtY;
    public Boolean eLbhX59K;
    public byte[] eTQUrp;
    public List eszJ2B0a;
    public Integer ivfTYNl;
    public String jAM6dcNA;
    public byte[] mK94T;
    public Long mTWLV;
    public String n84TFkA9;
    public String oyaOvpOs;
    public Integer q1ORKN;
    public Integer qLLw0g;
    public Long rJCQt16;
    public String rtsRj;
    public String sMxPLer;
    public Integer uTIfLNK0;
    public Long uYRSwDm;
    public Integer wtGiK9b;
    public Long yxejkub;
    public Boolean zDWsfFRp;
    public Integer zPJpxWz;
    public Boolean aXYSYCVY = Boolean.FALSE;
    public Boolean osx7Pl0E = null;
    public Boolean dUI84 = null;
    public Boolean oZ7qYn = null;
    public Boolean rjljd6i = null;
    public List eImdmIyv = new ArrayList();
    public List nyeBEo = new ArrayList();

    public Lx1jI() {
    }

    public byte[] aXYSYCVY() throws Rt.AAnYcst {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            if (this.aXYSYCVY.booleanValue() && this.eszJ2B0a.contains((byte) 1)) {
                dataOutputStream.write(1);
                dataOutputStream.writeByte(1);
            }
            if (this.uYRSwDm != null && this.eszJ2B0a.contains((byte) 2)) {
                dataOutputStream.write(2);
                N1vNRFSd.qLLw0g(this.uYRSwDm.longValue(), dataOutputStream);
            }
            if (this.jAM6dcNA != null && this.eszJ2B0a.contains((byte) 3)) {
                dataOutputStream.write(3);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.jAM6dcNA);
            }
            if (this.rtsRj != null && this.eszJ2B0a.contains((byte) 8)) {
                dataOutputStream.write(8);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.rtsRj);
            }
            if (this.mK94T != null && this.eszJ2B0a.contains((byte) 9)) {
                dataOutputStream.write(9);
                dataOutputStream.writeShort(this.mK94T.length);
                dataOutputStream.write(this.mK94T);
            }
            if (!this.nyeBEo.isEmpty() && this.eszJ2B0a.contains((byte) 126)) {
                for (Integer num : this.nyeBEo) {
                    dataOutputStream.write(11);
                    dataOutputStream.write(N1vNRFSd.eLbhX59K(num.intValue()));
                }
            }
            if (this.wtGiK9b != null && this.eszJ2B0a.contains(Byte.valueOf(ByteCompanionObject.MAX_VALUE))) {
                dataOutputStream.write(11);
                dataOutputStream.write(N1vNRFSd.eLbhX59K(this.wtGiK9b.intValue()));
            }
            if (this.yxejkub != null && this.eszJ2B0a.contains((byte) 17)) {
                dataOutputStream.write(17);
                N1vNRFSd.qLLw0g(this.yxejkub.longValue(), dataOutputStream);
            }
            if (this.oyaOvpOs != null && this.eszJ2B0a.contains((byte) 18)) {
                dataOutputStream.write(18);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.oyaOvpOs);
            }
            if (this.zPJpxWz != null && this.eszJ2B0a.contains((byte) 19)) {
                dataOutputStream.write(19);
                dataOutputStream.writeShort(this.zPJpxWz.intValue());
            }
            if (this.n84TFkA9 != null && this.eszJ2B0a.contains((byte) 21)) {
                dataOutputStream.write(21);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.n84TFkA9);
            }
            if (this.eTQUrp != null && this.eszJ2B0a.contains((byte) 22)) {
                dataOutputStream.write(22);
                dataOutputStream.writeShort(this.eTQUrp.length);
                dataOutputStream.write(this.eTQUrp);
            }
            if (this.eLbhX59K != null && this.eszJ2B0a.contains((byte) 23)) {
                dataOutputStream.write(23);
                dataOutputStream.write(this.eLbhX59K.booleanValue() ? 1 : 0);
            }
            if (this.mTWLV != null && this.eszJ2B0a.contains((byte) 24)) {
                dataOutputStream.write(24);
                N1vNRFSd.qLLw0g(this.mTWLV.longValue(), dataOutputStream);
            }
            if (this.zDWsfFRp != null && this.eszJ2B0a.contains((byte) 25)) {
                dataOutputStream.write(25);
                dataOutputStream.write(this.zDWsfFRp.booleanValue() ? 1 : 0);
            }
            if (this.bsO5Vo != null && this.eszJ2B0a.contains((byte) 26)) {
                dataOutputStream.write(26);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.bsO5Vo);
            }
            if (this.sMxPLer != null && this.eszJ2B0a.contains((byte) 28)) {
                dataOutputStream.write(28);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.sMxPLer);
            }
            if (this.c1pvtY != null && this.eszJ2B0a.contains((byte) 31)) {
                dataOutputStream.write(31);
                N1vNRFSd.aXYSYCVY(dataOutputStream, this.c1pvtY);
            }
            if (this.qLLw0g != null && this.eszJ2B0a.contains((byte) 33)) {
                dataOutputStream.write(33);
                dataOutputStream.writeShort(this.qLLw0g.intValue());
            }
            if (this.q1ORKN != null && this.eszJ2B0a.contains((byte) 34)) {
                dataOutputStream.write(34);
                dataOutputStream.writeShort(this.q1ORKN.intValue());
            }
            if (this.uTIfLNK0 != null && this.eszJ2B0a.contains((byte) 35)) {
                dataOutputStream.write(35);
                dataOutputStream.writeShort(this.uTIfLNK0.intValue());
            }
            if (this.ivfTYNl != null && this.eszJ2B0a.contains((byte) 36)) {
                dataOutputStream.write(36);
                dataOutputStream.writeByte(this.ivfTYNl.intValue());
            }
            if (this.osx7Pl0E != null && this.eszJ2B0a.contains((byte) 37)) {
                dataOutputStream.write(37);
                dataOutputStream.writeBoolean(this.osx7Pl0E.booleanValue());
            }
            List list = this.eImdmIyv;
            if (list != null && !list.isEmpty() && this.eszJ2B0a.contains((byte) 38)) {
                for (Jg4Z0Io9 jg4Z0Io9 : this.eImdmIyv) {
                    dataOutputStream.writeByte(38);
                    N1vNRFSd.aXYSYCVY(dataOutputStream, jg4Z0Io9.eszJ2B0a());
                    N1vNRFSd.aXYSYCVY(dataOutputStream, jg4Z0Io9.aXYSYCVY());
                }
            }
            if (this.rJCQt16 != null && this.eszJ2B0a.contains((byte) 39)) {
                dataOutputStream.write(39);
                N1vNRFSd.qLLw0g(this.rJCQt16.longValue(), dataOutputStream);
            }
            if (this.dUI84 != null && this.eszJ2B0a.contains((byte) 40)) {
                dataOutputStream.write(40);
                dataOutputStream.writeBoolean(this.dUI84.booleanValue());
            }
            if (this.oZ7qYn != null && this.eszJ2B0a.contains((byte) 41)) {
                dataOutputStream.write(41);
                dataOutputStream.writeBoolean(this.oZ7qYn.booleanValue());
            }
            if (this.rjljd6i != null && this.eszJ2B0a.contains((byte) 42)) {
                dataOutputStream.write(42);
                dataOutputStream.writeBoolean(this.rjljd6i.booleanValue());
            }
            int size = dataOutputStream.size();
            dataOutputStream.flush();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            byteArrayOutputStream2.write(N1vNRFSd.eLbhX59K(size));
            byteArrayOutputStream2.write(byteArrayOutputStream.toByteArray());
            return byteArrayOutputStream2.toByteArray();
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public void bsO5Vo(Integer num) {
        N1vNRFSd.oZ7qYn(num);
        this.qLLw0g = num;
    }

    public void c1pvtY(Boolean bool) {
        this.zDWsfFRp = bool;
    }

    public Integer dUI84() {
        return this.qLLw0g;
    }

    public void eImdmIyv(Long l10) {
        N1vNRFSd.dUI84(l10);
        this.yxejkub = l10;
    }

    public String eLbhX59K() {
        return this.oyaOvpOs;
    }

    public void eTQUrp(Integer num) {
        N1vNRFSd.oZ7qYn(num);
        this.q1ORKN = num;
    }

    public void eszJ2B0a(DataInputStream dataInputStream) throws IOException, Rt.AAnYcst {
        int iEszJ2B0a = N1vNRFSd.osx7Pl0E(dataInputStream).eszJ2B0a();
        if (iEszJ2B0a > 0) {
            byte[] bArr = new byte[iEszJ2B0a];
            dataInputStream.read(bArr, 0, iEszJ2B0a);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ArrayList arrayList = new ArrayList();
            DataInputStream dataInputStream2 = new DataInputStream(byteArrayInputStream);
            while (dataInputStream2.available() > 0) {
                byte b10 = dataInputStream2.readByte();
                if (!this.eszJ2B0a.contains(Byte.valueOf(b10))) {
                    dataInputStream2.close();
                    throw new Rt.AAnYcst(50000);
                }
                if (!arrayList.contains(Byte.valueOf(b10))) {
                    arrayList.add(Byte.valueOf(b10));
                } else if (b10 != 11 && b10 != 38) {
                    throw new Rt.AAnYcst(Rt.AAnYcst.REASON_CODE_DUPLICATE_PROPERTY);
                }
                if (b10 == 1) {
                    this.aXYSYCVY = Boolean.valueOf(dataInputStream2.readBoolean());
                } else if (b10 == 2) {
                    this.uYRSwDm = N1vNRFSd.zDWsfFRp(dataInputStream2);
                } else if (b10 == 3) {
                    this.jAM6dcNA = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 8) {
                    this.rtsRj = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 9) {
                    int i10 = dataInputStream2.readShort();
                    byte[] bArr2 = new byte[i10];
                    this.mK94T = bArr2;
                    dataInputStream2.read(bArr2, 0, i10);
                } else if (b10 == 11) {
                    int iEszJ2B0a2 = N1vNRFSd.osx7Pl0E(dataInputStream2).eszJ2B0a();
                    this.nyeBEo.add(Integer.valueOf(iEszJ2B0a2));
                    this.wtGiK9b = Integer.valueOf(iEszJ2B0a2);
                } else if (b10 == 17) {
                    this.yxejkub = N1vNRFSd.zDWsfFRp(dataInputStream2);
                } else if (b10 == 18) {
                    this.oyaOvpOs = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 19) {
                    this.zPJpxWz = Integer.valueOf(N1vNRFSd.ivfTYNl(dataInputStream2));
                } else if (b10 == 21) {
                    this.n84TFkA9 = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 22) {
                    int i11 = dataInputStream2.readShort();
                    byte[] bArr3 = new byte[i11];
                    this.eTQUrp = bArr3;
                    dataInputStream2.read(bArr3, 0, i11);
                } else if (b10 == 23) {
                    this.eLbhX59K = Boolean.valueOf(dataInputStream2.read() != 0);
                } else if (b10 == 24) {
                    this.mTWLV = N1vNRFSd.zDWsfFRp(dataInputStream2);
                } else if (b10 == 25) {
                    this.zDWsfFRp = Boolean.valueOf(dataInputStream2.read() != 0);
                } else if (b10 == 26) {
                    this.bsO5Vo = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 28) {
                    this.sMxPLer = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 31) {
                    this.c1pvtY = N1vNRFSd.eszJ2B0a(dataInputStream2);
                } else if (b10 == 33) {
                    this.qLLw0g = Integer.valueOf(dataInputStream2.readShort());
                } else if (b10 == 34) {
                    this.q1ORKN = Integer.valueOf(dataInputStream2.readShort());
                } else if (b10 == 35) {
                    this.uTIfLNK0 = Integer.valueOf(dataInputStream2.readShort());
                } else if (b10 == 36) {
                    this.ivfTYNl = Integer.valueOf(dataInputStream2.read());
                } else if (b10 == 37) {
                    this.osx7Pl0E = Boolean.valueOf(dataInputStream2.readBoolean());
                } else if (b10 == 38) {
                    this.eImdmIyv.add(new Jg4Z0Io9(N1vNRFSd.eszJ2B0a(dataInputStream2), N1vNRFSd.eszJ2B0a(dataInputStream2)));
                } else if (b10 == 39) {
                    this.rJCQt16 = N1vNRFSd.zDWsfFRp(dataInputStream2);
                } else if (b10 == 40) {
                    this.dUI84 = Boolean.valueOf(dataInputStream2.readBoolean());
                } else if (b10 == 41) {
                    this.oZ7qYn = Boolean.valueOf(dataInputStream2.readBoolean());
                } else {
                    if (b10 != 42) {
                        dataInputStream2.close();
                        throw new Rt.AAnYcst(50000);
                    }
                    this.rjljd6i = Boolean.valueOf(dataInputStream2.readBoolean());
                }
            }
        }
    }

    public Integer ivfTYNl() {
        return this.ivfTYNl;
    }

    public void jAM6dcNA(byte[] bArr) {
        this.eTQUrp = bArr;
    }

    public void mK94T(Integer num) {
        N1vNRFSd.oZ7qYn(num);
        this.uTIfLNK0 = num;
    }

    public boolean mTWLV() {
        Boolean bool = this.oZ7qYn;
        return bool == null || bool.booleanValue();
    }

    public void n84TFkA9(String str) {
        this.c1pvtY = str;
    }

    public void nyeBEo(List list) {
        this.eImdmIyv = list;
    }

    public Integer oZ7qYn() {
        return this.zPJpxWz;
    }

    public String osx7Pl0E() {
        return this.c1pvtY;
    }

    public void oyaOvpOs(Long l10) {
        N1vNRFSd.dUI84(l10);
        this.rJCQt16 = l10;
    }

    public Integer q1ORKN() {
        return this.q1ORKN;
    }

    public Integer qLLw0g() {
        return this.uTIfLNK0;
    }

    public boolean rJCQt16() {
        Boolean bool = this.dUI84;
        return bool == null || bool.booleanValue();
    }

    public String rjljd6i() {
        return this.sMxPLer;
    }

    public void rtsRj(String str) {
        this.n84TFkA9 = str;
    }

    public void sMxPLer(Boolean bool) {
        this.eLbhX59K = bool;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MqttProperties [validProperties=" + this.eszJ2B0a);
        if (this.zDWsfFRp != null) {
            sb2.append(", requestResponseInfo=" + this.zDWsfFRp);
        }
        if (this.eLbhX59K != null) {
            sb2.append(", requestProblemInfo=" + this.eLbhX59K);
        }
        if (this.mTWLV != null) {
            sb2.append(", willDelayInterval=" + this.mTWLV);
        }
        if (this.qLLw0g != null) {
            sb2.append(", receiveMaximum=" + this.qLLw0g);
        }
        if (this.ivfTYNl != null) {
            sb2.append(", maximumQoS=" + this.ivfTYNl);
        }
        if (this.rJCQt16 != null) {
            sb2.append(", maximumPacketSize=" + this.rJCQt16);
        }
        if (this.osx7Pl0E != null) {
            sb2.append(", retainAvailable=" + this.osx7Pl0E);
        }
        if (this.oyaOvpOs != null) {
            sb2.append(", assignedClientIdentifier=" + this.oyaOvpOs);
        }
        if (this.q1ORKN != null) {
            sb2.append(", topicAliasMaximum=" + this.q1ORKN);
        }
        if (this.uTIfLNK0 != null) {
            sb2.append(", topicAlias=" + this.uTIfLNK0);
        }
        if (this.zPJpxWz != null) {
            sb2.append(", serverKeepAlive=" + this.zPJpxWz);
        }
        if (this.bsO5Vo != null) {
            sb2.append(", responseInfo=" + this.bsO5Vo);
        }
        if (this.sMxPLer != null) {
            sb2.append(", serverReference=" + this.sMxPLer);
        }
        if (this.dUI84 != null) {
            sb2.append(", wildcardSubscriptionsAvailable=" + this.dUI84);
        }
        if (this.oZ7qYn != null) {
            sb2.append(", subscriptionIdentifiersAvailable=" + this.oZ7qYn);
        }
        if (this.rjljd6i != null) {
            sb2.append(", sharedSubscriptionAvailable=" + this.rjljd6i);
        }
        if (this.yxejkub != null) {
            sb2.append(", sessionExpiryInterval=" + this.yxejkub);
        }
        if (this.n84TFkA9 != null) {
            sb2.append(", authenticationMethod=" + this.n84TFkA9);
        }
        if (this.eTQUrp != null) {
            sb2.append(", authenticationData=" + Arrays.toString(this.eTQUrp));
        }
        if (this.c1pvtY != null) {
            sb2.append(", reasonString=" + this.c1pvtY);
        }
        List list = this.eImdmIyv;
        if (list != null && list.size() != 0) {
            sb2.append(", userProperties=" + this.eImdmIyv);
        }
        if (this.aXYSYCVY.booleanValue()) {
            sb2.append(", isUTF8=" + this.aXYSYCVY);
        }
        if (this.uYRSwDm != null) {
            sb2.append(", messageExpiryInterval=" + this.uYRSwDm);
        }
        if (this.jAM6dcNA != null) {
            sb2.append(", contentType=" + this.jAM6dcNA);
        }
        if (this.rtsRj != null) {
            sb2.append(", responseTopic=" + this.rtsRj);
        }
        if (this.mK94T != null) {
            sb2.append(", correlationData=" + Arrays.toString(this.mK94T));
        }
        if (this.nyeBEo.size() != 0) {
            sb2.append(", subscriptionIdentifiers=" + this.nyeBEo);
        }
        sb2.append("]");
        return sb2.toString();
    }

    public List uTIfLNK0() {
        return this.eImdmIyv;
    }

    public Boolean uYRSwDm() {
        Boolean bool = this.osx7Pl0E;
        return (bool == null || bool.booleanValue()) ? Boolean.TRUE : Boolean.FALSE;
    }

    public void wtGiK9b(Byte[] bArr) {
        this.eszJ2B0a = Arrays.asList(bArr);
    }

    public boolean yxejkub() {
        Boolean bool = this.rjljd6i;
        return bool == null || bool.booleanValue();
    }

    public Long zDWsfFRp() {
        return this.rJCQt16;
    }

    public List zPJpxWz() {
        return this.nyeBEo;
    }

    public Lx1jI(Byte[] bArr) {
        this.eszJ2B0a = Arrays.asList(bArr);
    }
}
