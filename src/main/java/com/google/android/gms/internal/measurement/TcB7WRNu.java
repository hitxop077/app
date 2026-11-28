package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TcB7WRNu extends IOException {
    public TcB7WRNu(String str) {
        super(str);
    }

    public static V1NyTkH zza() {
        return new V1NyTkH("Protocol message tag had invalid wire type.");
    }

    public static TcB7WRNu zzb() {
        return new TcB7WRNu("Protocol message end-group tag did not match expected tag.");
    }

    public static TcB7WRNu zzc() {
        return new TcB7WRNu("Protocol message contained an invalid tag (zero).");
    }

    public static TcB7WRNu zzd() {
        return new TcB7WRNu("Protocol message had invalid UTF-8.");
    }

    public static TcB7WRNu zze() {
        return new TcB7WRNu("CodedInputStream encountered a malformed varint.");
    }

    public static TcB7WRNu zzf() {
        return new TcB7WRNu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static TcB7WRNu zzg() {
        return new TcB7WRNu("Failed to parse the message.");
    }

    public static TcB7WRNu zzh() {
        return new TcB7WRNu("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static TcB7WRNu zzi() {
        return new TcB7WRNu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
