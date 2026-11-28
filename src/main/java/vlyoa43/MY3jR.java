package vlyoa43;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import b9h6jsx2.HicDZW;
import b9h6jsx2.W7Cnq5;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import zuh13n.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements SharedPreferences {
    public final List aXYSYCVY = new ArrayList();
    public final String eLbhX59K;
    public final SharedPreferences eszJ2B0a;
    public final b9h6jsx2.MY3jR ivfTYNl;
    public final b9h6jsx2.LNd998w osx7Pl0E;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SharedPreferences.Editor {
        public final SharedPreferences.Editor aXYSYCVY;
        public final MY3jR eszJ2B0a;
        public AtomicBoolean zDWsfFRp = new AtomicBoolean(false);
        public final List eLbhX59K = new CopyOnWriteArrayList();

        public AAnYcst(MY3jR mY3jR, SharedPreferences.Editor editor) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = editor;
        }

        public final void aXYSYCVY() {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.eszJ2B0a.aXYSYCVY) {
                Iterator it2 = this.eLbhX59K.iterator();
                while (it2.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.eszJ2B0a, (String) it2.next());
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            eszJ2B0a();
            this.aXYSYCVY.apply();
            aXYSYCVY();
            this.eLbhX59K.clear();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.zDWsfFRp.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            eszJ2B0a();
            try {
                return this.aXYSYCVY.commit();
            } finally {
                aXYSYCVY();
                this.eLbhX59K.clear();
            }
        }

        public final void eLbhX59K(String str, byte[] bArr) {
            if (this.eszJ2B0a.osx7Pl0E(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.eLbhX59K.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair pairZDWsfFRp = this.eszJ2B0a.zDWsfFRp(str, bArr);
                this.aXYSYCVY.putString((String) pairZDWsfFRp.first, (String) pairZDWsfFRp.second);
            } catch (GeneralSecurityException e10) {
                throw new SecurityException("Could not encrypt data: " + e10.getMessage(), e10);
            }
        }

        public final void eszJ2B0a() {
            if (this.zDWsfFRp.getAndSet(false)) {
                for (String str : this.eszJ2B0a.getAll().keySet()) {
                    if (!this.eLbhX59K.contains(str) && !this.eszJ2B0a.osx7Pl0E(str)) {
                        this.aXYSYCVY.remove(this.eszJ2B0a.eLbhX59K(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(RFQ3AA8.BOOLEAN.getId());
            byteBufferAllocate.put(z10 ? (byte) 1 : (byte) 0);
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(RFQ3AA8.FLOAT.getId());
            byteBufferAllocate.putFloat(f10);
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(RFQ3AA8.INT.getId());
            byteBufferAllocate.putInt(i10);
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j10) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(RFQ3AA8.LONG.getId());
            byteBufferAllocate.putLong(j10);
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(RFQ3AA8.STRING.getId());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set set) {
            if (set == null) {
                set = new ArraySet();
                set.add("__NULL__");
            }
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                byte[] bytes = ((String) it2.next()).getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(RFQ3AA8.STRING_SET.getId());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            eLbhX59K(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            if (!this.eszJ2B0a.osx7Pl0E(str)) {
                this.aXYSYCVY.remove(this.eszJ2B0a.eLbhX59K(str));
                this.eLbhX59K.remove(str);
                return this;
            }
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        AES256_SIV(p003a.MY3jR.zPJpxWz());

        private final W7Cnq5 mDeterministicAeadKeyTemplate;

        LNd998w(W7Cnq5 w7Cnq5) {
            this.mDeterministicAeadKeyTemplate = w7Cnq5;
        }

        public W7Cnq5 getKeyTemplate() {
            return this.mDeterministicAeadKeyTemplate;
        }
    }

    /* JADX INFO: renamed from: vlyoa43.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C2299MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[RFQ3AA8.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[RFQ3AA8.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[RFQ3AA8.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[RFQ3AA8.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        AES256_GCM(XbU7b.zPJpxWz());

        private final W7Cnq5 mAeadKeyTemplate;

        N1vNRFSd(W7Cnq5 w7Cnq5) {
            this.mAeadKeyTemplate = w7Cnq5;
        }

        public W7Cnq5 getKeyTemplate() {
            return this.mAeadKeyTemplate;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);

        private final int mId;

        RFQ3AA8(int i10) {
            this.mId = i10;
        }

        public static RFQ3AA8 fromId(int i10) {
            if (i10 == 0) {
                return STRING;
            }
            if (i10 == 1) {
                return STRING_SET;
            }
            if (i10 == 2) {
                return INT;
            }
            if (i10 == 3) {
                return LONG;
            }
            if (i10 == 4) {
                return FLOAT;
            }
            if (i10 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        public int getId() {
            return this.mId;
        }
    }

    public MY3jR(String str, String str2, SharedPreferences sharedPreferences, b9h6jsx2.MY3jR mY3jR, b9h6jsx2.LNd998w lNd998w) {
        this.eLbhX59K = str;
        this.eszJ2B0a = sharedPreferences;
        this.zDWsfFRp = str2;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = lNd998w;
    }

    public static SharedPreferences eszJ2B0a(String str, String str2, Context context, LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
        p003a.AAnYcst.aXYSYCVY();
        zuh13n.MY3jR.aXYSYCVY();
        HicDZW hicDZWELbhX59K = new b.MY3jR.AAnYcst().oZ7qYn(lNd998w.getKeyTemplate()).zPJpxWz(context, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).rjljd6i("android-keystore://" + str2).zDWsfFRp().eLbhX59K();
        HicDZW hicDZWELbhX59K2 = new b.MY3jR.AAnYcst().oZ7qYn(n1vNRFSd.getKeyTemplate()).zPJpxWz(context, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).rjljd6i("android-keystore://" + str2).zDWsfFRp().eLbhX59K();
        return new MY3jR(str, str2, context.getSharedPreferences(str, 0), (b9h6jsx2.MY3jR) hicDZWELbhX59K2.oZ7qYn(b9h6jsx2.MY3jR.class), (b9h6jsx2.LNd998w) hicDZWELbhX59K.oZ7qYn(b9h6jsx2.LNd998w.class));
    }

    public String aXYSYCVY(String str) {
        try {
            String str2 = new String(this.osx7Pl0E.eszJ2B0a(p153f.XbU7b.eszJ2B0a(str, 0), this.eLbhX59K.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not decrypt key. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!osx7Pl0E(str)) {
            return this.eszJ2B0a.contains(eLbhX59K(str));
        }
        throw new SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    public String eLbhX59K(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return p153f.XbU7b.zDWsfFRp(this.osx7Pl0E.aXYSYCVY(str.getBytes(StandardCharsets.UTF_8), this.eLbhX59K.getBytes()));
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not encrypt key. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new AAnYcst(this, this.eszJ2B0a.edit());
    }

    @Override // android.content.SharedPreferences
    public Map getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.eszJ2B0a.getAll().entrySet()) {
            if (!osx7Pl0E(entry.getKey())) {
                String strAXYSYCVY = aXYSYCVY(entry.getKey());
                map.put(strAXYSYCVY, ivfTYNl(strAXYSYCVY));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        Object objIvfTYNl = ivfTYNl(str);
        return (objIvfTYNl == null || !(objIvfTYNl instanceof Boolean)) ? z10 : ((Boolean) objIvfTYNl).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        Object objIvfTYNl = ivfTYNl(str);
        return (objIvfTYNl == null || !(objIvfTYNl instanceof Float)) ? f10 : ((Float) objIvfTYNl).floatValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        Object objIvfTYNl = ivfTYNl(str);
        return (objIvfTYNl == null || !(objIvfTYNl instanceof Integer)) ? i10 : ((Integer) objIvfTYNl).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        Object objIvfTYNl = ivfTYNl(str);
        return (objIvfTYNl == null || !(objIvfTYNl instanceof Long)) ? j10 : ((Long) objIvfTYNl).longValue();
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objIvfTYNl = ivfTYNl(str);
        return (objIvfTYNl == null || !(objIvfTYNl instanceof String)) ? str2 : (String) objIvfTYNl;
    }

    @Override // android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        Object objIvfTYNl = ivfTYNl(str);
        Set arraySet = objIvfTYNl instanceof Set ? (Set) objIvfTYNl : new ArraySet();
        return arraySet.size() > 0 ? arraySet : set;
    }

    public final Object ivfTYNl(String str) {
        if (osx7Pl0E(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strELbhX59K = eLbhX59K(str);
            String string = this.eszJ2B0a.getString(strELbhX59K, null);
            if (string != null) {
                byte[] bArrEszJ2B0a = p153f.XbU7b.eszJ2B0a(string, 0);
                b9h6jsx2.MY3jR mY3jR = this.ivfTYNl;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(mY3jR.aXYSYCVY(bArrEszJ2B0a, strELbhX59K.getBytes(charset)));
                byteBufferWrap.position(0);
                switch (C2299MY3jR.eszJ2B0a[RFQ3AA8.fromId(byteBufferWrap.getInt()).ordinal()]) {
                    case 1:
                        int i10 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i10);
                        String string2 = charset.decode(byteBufferSlice).toString();
                        if (string2.equals("__NULL__")) {
                            return null;
                        }
                        return string2;
                    case 2:
                        return Integer.valueOf(byteBufferWrap.getInt());
                    case 3:
                        return Long.valueOf(byteBufferWrap.getLong());
                    case 4:
                        return Float.valueOf(byteBufferWrap.getFloat());
                    case 5:
                        return Boolean.valueOf(byteBufferWrap.get() != 0);
                    case 6:
                        ArraySet arraySet = new ArraySet();
                        while (byteBufferWrap.hasRemaining()) {
                            int i11 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i11);
                            byteBufferWrap.position(byteBufferWrap.position() + i11);
                            arraySet.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                        }
                        if (arraySet.size() == 1 && "__NULL__".equals(arraySet.valueAt(0))) {
                            return null;
                        }
                        return arraySet;
                    default:
                        break;
                }
            }
            return null;
        } catch (GeneralSecurityException e10) {
            throw new SecurityException("Could not decrypt value. " + e10.getMessage(), e10);
        }
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.aXYSYCVY.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.aXYSYCVY.remove(onSharedPreferenceChangeListener);
    }

    public Pair zDWsfFRp(String str, byte[] bArr) {
        String strELbhX59K = eLbhX59K(str);
        return new Pair(strELbhX59K, p153f.XbU7b.zDWsfFRp(this.ivfTYNl.eszJ2B0a(bArr, strELbhX59K.getBytes(StandardCharsets.UTF_8))));
    }

    public boolean osx7Pl0E(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || gVZkz.IpWIDQtCbo.equals(str);
    }
}
