package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.utils.PBNetworkAppUtility;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CPitRVD extends SSLSocketFactory {
    public final SSLSocketFactory eszJ2B0a;

    public CPitRVD(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
        this.eszJ2B0a = sSLContext.getSocketFactory();
    }

    public static Socket eszJ2B0a(Socket socket) {
        if (socket != null && (socket instanceof SSLSocket)) {
            if (PBNetworkModule.isTls13() && PBNetworkAppUtility.getOSVersion() >= 29) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.3", "TLSv1.2"});
                return socket;
            }
            ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        return eszJ2B0a(this.eszJ2B0a.createSocket());
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.eszJ2B0a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.eszJ2B0a.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z10) {
        return eszJ2B0a(this.eszJ2B0a.createSocket(socket, str, i10, z10));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) {
        return eszJ2B0a(this.eszJ2B0a.createSocket(str, i10));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
        return eszJ2B0a(this.eszJ2B0a.createSocket(str, i10, inetAddress, i11));
    }

    public CPitRVD() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, null, null);
        this.eszJ2B0a = sSLContext.getSocketFactory();
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) {
        return eszJ2B0a(this.eszJ2B0a.createSocket(inetAddress, i10));
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
        return eszJ2B0a(this.eszJ2B0a.createSocket(inetAddress, i10, inetAddress2, i11));
    }
}
