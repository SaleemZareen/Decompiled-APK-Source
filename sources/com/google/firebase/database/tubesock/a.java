package com.google.firebase.database.tubesock;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MessageBuilderFactory.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: com.google.firebase.database.tubesock.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MessageBuilderFactory.java */
    static class C0267a implements b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8986b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<byte[]> f8985a = new ArrayList();

        C0267a() {
        }

        @Override // com.google.firebase.database.tubesock.a.b
        public boolean a(byte[] bArr) {
            this.f8985a.add(bArr);
            this.f8986b += bArr.length;
            return true;
        }

        @Override // com.google.firebase.database.tubesock.a.b
        public f b() {
            byte[] bArr = new byte[this.f8986b];
            int length = 0;
            for (int i = 0; i < this.f8985a.size(); i++) {
                byte[] bArr2 = this.f8985a.get(i);
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return new f(bArr);
        }
    }

    /* JADX INFO: compiled from: MessageBuilderFactory.java */
    interface b {
        boolean a(byte[] bArr);

        f b();
    }

    /* JADX INFO: compiled from: MessageBuilderFactory.java */
    static class c implements b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ThreadLocal<CharsetDecoder> f8987c = new C0268a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f8988a = new StringBuilder();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteBuffer f8989b;

        /* JADX INFO: renamed from: com.google.firebase.database.tubesock.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MessageBuilderFactory.java */
        class C0268a extends ThreadLocal<CharsetDecoder> {
            C0268a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CharsetDecoder initialValue() {
                CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
                charsetDecoderNewDecoder.onMalformedInput(CodingErrorAction.REPORT);
                charsetDecoderNewDecoder.onUnmappableCharacter(CodingErrorAction.REPORT);
                return charsetDecoderNewDecoder;
            }
        }

        /* JADX INFO: compiled from: MessageBuilderFactory.java */
        class b extends ThreadLocal<CharsetEncoder> {
            b() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CharsetEncoder initialValue() {
                CharsetEncoder charsetEncoderNewEncoder = Charset.forName("UTF8").newEncoder();
                charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
                charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
                return charsetEncoderNewEncoder;
            }
        }

        static {
            new b();
        }

        c() {
        }

        private String c(byte[] bArr) {
            try {
                return f8987c.get().decode(ByteBuffer.wrap(bArr)).toString();
            } catch (CharacterCodingException unused) {
                return null;
            }
        }

        @Override // com.google.firebase.database.tubesock.a.b
        public boolean a(byte[] bArr) {
            String strC = c(bArr);
            if (strC == null) {
                return false;
            }
            this.f8988a.append(strC);
            return true;
        }

        @Override // com.google.firebase.database.tubesock.a.b
        public f b() {
            if (this.f8989b != null) {
                return null;
            }
            return new f(this.f8988a.toString());
        }
    }

    static b a(byte b2) {
        return b2 == 2 ? new C0267a() : new c();
    }
}
