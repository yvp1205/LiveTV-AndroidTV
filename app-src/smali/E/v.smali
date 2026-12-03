.class public abstract LE/v;
.super Lv/f;
.source "SourceFile"


# static fields
.field public static final K0:[B


# instance fields
.field public final A:LE/m;

.field public A0:J

.field public final B:LE/k;

.field public B0:Z

.field public final C:F

.field public C0:Z

.field public final D:Lu/f;

.field public D0:Z

.field public final E:Lu/f;

.field public E0:Z

.field public final F:Lu/f;

.field public F0:Lv/m;

.field public final G:LE/i;

.field public G0:Lv/g;

.field public final H:Landroid/media/MediaCodec$BufferInfo;

.field public H0:LE/u;

.field public final I:Ljava/util/ArrayDeque;

.field public I0:J

.field public final J:Lx/z;

.field public J0:Z

.field public K:Lo/n;

.field public L:Lo/n;

.field public M:LA/c;

.field public N:LA/c;

.field public O:Lv/E;

.field public P:Landroid/media/MediaCrypto;

.field public final Q:J

.field public R:F

.field public S:F

.field public T:LE/n;

.field public U:Lo/n;

.field public V:Landroid/media/MediaFormat;

.field public W:Z

.field public X:F

.field public Y:Ljava/util/ArrayDeque;

.field public Z:LE/t;

.field public a0:LE/q;

.field public b0:I

.field public c0:Z

.field public d0:Z

.field public e0:Z

.field public f0:Z

.field public g0:Z

.field public h0:Z

.field public i0:J

.field public j0:J

.field public k0:I

.field public l0:I

.field public m0:Ljava/nio/ByteBuffer;

.field public n0:Z

.field public o0:Z

.field public p0:Z

.field public q0:Z

.field public r0:Z

.field public s0:Z

.field public t0:I

.field public u0:I

.field public v0:I

.field public w0:Z

.field public x0:Z

.field public y0:Z

.field public z0:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x26

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LE/v;->K0:[B

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x67t
        0x42t
        -0x40t
        0xbt
        -0x26t
        0x25t
        -0x70t
        0x0t
        0x0t
        0x1t
        0x68t
        -0x32t
        0xft
        0x13t
        0x20t
        0x0t
        0x0t
        0x1t
        0x65t
        -0x78t
        -0x7ct
        0xdt
        -0x32t
        0x71t
        0x18t
        -0x60t
        0x0t
        0x2ft
        -0x41t
        0x1ct
        0x31t
        -0x3dt
        0x27t
        0x5dt
        0x78t
    .end array-data
.end method

.method public constructor <init>(ILE/m;F)V
    .locals 3

    .line 1
    sget-object v0, LE/k;->k:LE/k;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lv/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LE/v;->A:LE/m;

    .line 7
    .line 8
    iput-object v0, p0, LE/v;->B:LE/k;

    .line 9
    .line 10
    iput p3, p0, LE/v;->C:F

    .line 11
    .line 12
    new-instance p1, Lu/f;

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-direct {p1, p2}, Lu/f;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, LE/v;->D:Lu/f;

    .line 19
    .line 20
    new-instance p1, Lu/f;

    .line 21
    .line 22
    invoke-direct {p1, p2}, Lu/f;-><init>(I)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LE/v;->E:Lu/f;

    .line 26
    .line 27
    new-instance p1, Lu/f;

    .line 28
    .line 29
    const/4 p3, 0x2

    .line 30
    invoke-direct {p1, p3}, Lu/f;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LE/v;->F:Lu/f;

    .line 34
    .line 35
    new-instance p1, LE/i;

    .line 36
    .line 37
    invoke-direct {p1, p3}, Lu/f;-><init>(I)V

    .line 38
    .line 39
    .line 40
    const/16 v0, 0x20

    .line 41
    .line 42
    iput v0, p1, LE/i;->u:I

    .line 43
    .line 44
    iput-object p1, p0, LE/v;->G:LE/i;

    .line 45
    .line 46
    new-instance v0, Landroid/media/MediaCodec$BufferInfo;

    .line 47
    .line 48
    invoke-direct {v0}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object v0, p0, LE/v;->H:Landroid/media/MediaCodec$BufferInfo;

    .line 52
    .line 53
    const/high16 v0, 0x3f800000    # 1.0f

    .line 54
    .line 55
    iput v0, p0, LE/v;->R:F

    .line 56
    .line 57
    iput v0, p0, LE/v;->S:F

    .line 58
    .line 59
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    iput-wide v0, p0, LE/v;->Q:J

    .line 65
    .line 66
    new-instance v2, Ljava/util/ArrayDeque;

    .line 67
    .line 68
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v2, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 72
    .line 73
    sget-object v2, LE/u;->e:LE/u;

    .line 74
    .line 75
    iput-object v2, p0, LE/v;->H0:LE/u;

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Lu/f;->j(I)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p1, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 81
    .line 82
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 87
    .line 88
    .line 89
    new-instance p1, Lx/z;

    .line 90
    .line 91
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 92
    .line 93
    .line 94
    sget-object v2, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 95
    .line 96
    iput-object v2, p1, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 97
    .line 98
    iput p2, p1, Lx/z;->c:I

    .line 99
    .line 100
    iput p3, p1, Lx/z;->b:I

    .line 101
    .line 102
    iput-object p1, p0, LE/v;->J:Lx/z;

    .line 103
    .line 104
    const/high16 p1, -0x40800000    # -1.0f

    .line 105
    .line 106
    iput p1, p0, LE/v;->X:F

    .line 107
    .line 108
    iput p2, p0, LE/v;->b0:I

    .line 109
    .line 110
    iput p2, p0, LE/v;->t0:I

    .line 111
    .line 112
    const/4 p1, -0x1

    .line 113
    iput p1, p0, LE/v;->k0:I

    .line 114
    .line 115
    iput p1, p0, LE/v;->l0:I

    .line 116
    .line 117
    iput-wide v0, p0, LE/v;->j0:J

    .line 118
    .line 119
    iput-wide v0, p0, LE/v;->z0:J

    .line 120
    .line 121
    iput-wide v0, p0, LE/v;->A0:J

    .line 122
    .line 123
    iput-wide v0, p0, LE/v;->I0:J

    .line 124
    .line 125
    iput-wide v0, p0, LE/v;->i0:J

    .line 126
    .line 127
    iput p2, p0, LE/v;->u0:I

    .line 128
    .line 129
    iput p2, p0, LE/v;->v0:I

    .line 130
    .line 131
    new-instance p1, Lv/g;

    .line 132
    .line 133
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 134
    .line 135
    .line 136
    iput-object p1, p0, LE/v;->G0:Lv/g;

    .line 137
    .line 138
    return-void
.end method


# virtual methods
.method public A(FF)V
    .locals 0

    .line 1
    iput p1, p0, LE/v;->R:F

    .line 2
    .line 3
    iput p2, p0, LE/v;->S:F

    .line 4
    .line 5
    iget-object p1, p0, LE/v;->U:Lo/n;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LE/v;->u0(Lo/n;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final B(Lo/n;)I
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LE/v;->B:LE/k;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LE/v;->t0(LE/k;Lo/n;)I

    .line 4
    .line 5
    .line 6
    move-result p1
    :try_end_0
    .catch LE/z; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return p1

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/16 v1, 0xfa2

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p0, v0, p1, v2, v1}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    throw p1
.end method

.method public final C()I
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    return v0
.end method

.method public final D(JJ)Z
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LE/v;->C0:Z

    .line 4
    .line 5
    const/4 v15, 0x1

    .line 6
    xor-int/2addr v1, v15

    .line 7
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LE/v;->G:LE/i;

    .line 11
    .line 12
    invoke-virtual {v1}, LE/i;->m()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/4 v3, 0x4

    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v6, v1, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 20
    .line 21
    iget v7, v0, LE/v;->l0:I

    .line 22
    .line 23
    iget v9, v1, LE/i;->t:I

    .line 24
    .line 25
    iget-wide v10, v1, Lu/f;->p:J

    .line 26
    .line 27
    iget-wide v12, v0, Lv/f;->u:J

    .line 28
    .line 29
    iget-wide v4, v1, LE/i;->s:J

    .line 30
    .line 31
    invoke-virtual {v0, v12, v13, v4, v5}, LE/v;->U(JJ)Z

    .line 32
    .line 33
    .line 34
    move-result v12

    .line 35
    invoke-virtual {v1, v3}, Ls/d;->g(I)Z

    .line 36
    .line 37
    .line 38
    move-result v13

    .line 39
    iget-object v14, v0, LE/v;->L:Lo/n;

    .line 40
    .line 41
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v8, 0x0

    .line 46
    move-wide/from16 v3, p3

    .line 47
    .line 48
    move-object v15, v1

    .line 49
    move-wide/from16 v1, p1

    .line 50
    .line 51
    invoke-virtual/range {v0 .. v14}, LE/v;->i0(JJLE/n;Ljava/nio/ByteBuffer;IIIJZZLo/n;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    iget-wide v1, v15, LE/i;->s:J

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, LE/v;->d0(J)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v15}, LE/i;->h()V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/16 v16, 0x0

    .line 67
    .line 68
    goto/16 :goto_14

    .line 69
    .line 70
    :cond_1
    move-object v15, v1

    .line 71
    :goto_0
    iget-boolean v1, v0, LE/v;->B0:Z

    .line 72
    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    const/4 v1, 0x1

    .line 76
    iput-boolean v1, v0, LE/v;->C0:Z

    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    return v2

    .line 80
    :cond_2
    const/4 v2, 0x0

    .line 81
    iget-boolean v1, v0, LE/v;->q0:Z

    .line 82
    .line 83
    iget-object v3, v0, LE/v;->F:Lu/f;

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    invoke-virtual {v15, v3}, LE/i;->l(Lu/f;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 92
    .line 93
    .line 94
    iput-boolean v2, v0, LE/v;->q0:Z

    .line 95
    .line 96
    :cond_3
    iget-boolean v1, v0, LE/v;->r0:Z

    .line 97
    .line 98
    if-eqz v1, :cond_6

    .line 99
    .line 100
    invoke-virtual {v15}, LE/i;->m()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    :cond_4
    :goto_1
    const/16 v17, 0x1

    .line 107
    .line 108
    goto/16 :goto_15

    .line 109
    .line 110
    :cond_5
    invoke-virtual {v0}, LE/v;->G()V

    .line 111
    .line 112
    .line 113
    iput-boolean v2, v0, LE/v;->r0:Z

    .line 114
    .line 115
    invoke-virtual {v0}, LE/v;->V()V

    .line 116
    .line 117
    .line 118
    iget-boolean v1, v0, LE/v;->p0:Z

    .line 119
    .line 120
    if-nez v1, :cond_6

    .line 121
    .line 122
    move/from16 v16, v2

    .line 123
    .line 124
    goto/16 :goto_14

    .line 125
    .line 126
    :cond_6
    iget-boolean v1, v0, LE/v;->B0:Z

    .line 127
    .line 128
    const/16 v17, 0x1

    .line 129
    .line 130
    xor-int/lit8 v1, v1, 0x1

    .line 131
    .line 132
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Lv/f;->l:Ll1/n;

    .line 136
    .line 137
    invoke-virtual {v1}, Ll1/n;->j()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v3}, Lu/f;->h()V

    .line 141
    .line 142
    .line 143
    :goto_2
    invoke-virtual {v3}, Lu/f;->h()V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1, v3, v2}, Lv/f;->w(Ll1/n;Lu/f;I)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    const/4 v5, -0x5

    .line 151
    if-eq v4, v5, :cond_21

    .line 152
    .line 153
    const/4 v5, -0x4

    .line 154
    if-eq v4, v5, :cond_8

    .line 155
    .line 156
    const/4 v1, -0x3

    .line 157
    if-ne v4, v1, :cond_7

    .line 158
    .line 159
    invoke-virtual {v0}, Lv/f;->k()Z

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    if-eqz v1, :cond_22

    .line 164
    .line 165
    iget-wide v3, v0, LE/v;->z0:J

    .line 166
    .line 167
    iput-wide v3, v0, LE/v;->A0:J

    .line 168
    .line 169
    goto/16 :goto_13

    .line 170
    .line 171
    :cond_7
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 172
    .line 173
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 174
    .line 175
    .line 176
    throw v1

    .line 177
    :cond_8
    const/4 v4, 0x4

    .line 178
    invoke-virtual {v3, v4}, Ls/d;->g(I)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_9

    .line 183
    .line 184
    const/4 v5, 0x1

    .line 185
    iput-boolean v5, v0, LE/v;->B0:Z

    .line 186
    .line 187
    iget-wide v3, v0, LE/v;->z0:J

    .line 188
    .line 189
    iput-wide v3, v0, LE/v;->A0:J

    .line 190
    .line 191
    goto/16 :goto_13

    .line 192
    .line 193
    :cond_9
    iget-wide v5, v0, LE/v;->z0:J

    .line 194
    .line 195
    iget-wide v7, v3, Lu/f;->p:J

    .line 196
    .line 197
    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 198
    .line 199
    .line 200
    move-result-wide v5

    .line 201
    iput-wide v5, v0, LE/v;->z0:J

    .line 202
    .line 203
    invoke-virtual {v0}, Lv/f;->k()Z

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-nez v5, :cond_a

    .line 208
    .line 209
    iget-object v5, v0, LE/v;->E:Lu/f;

    .line 210
    .line 211
    const/high16 v6, 0x20000000

    .line 212
    .line 213
    invoke-virtual {v5, v6}, Ls/d;->g(I)Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-eqz v5, :cond_b

    .line 218
    .line 219
    :cond_a
    iget-wide v5, v0, LE/v;->z0:J

    .line 220
    .line 221
    iput-wide v5, v0, LE/v;->A0:J

    .line 222
    .line 223
    :cond_b
    iget-boolean v5, v0, LE/v;->D0:Z

    .line 224
    .line 225
    const/16 v6, 0x8

    .line 226
    .line 227
    const/16 v7, 0xff

    .line 228
    .line 229
    const/4 v8, 0x0

    .line 230
    const-string v9, "audio/opus"

    .line 231
    .line 232
    if-eqz v5, :cond_d

    .line 233
    .line 234
    iget-object v5, v0, LE/v;->K:Lo/n;

    .line 235
    .line 236
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    iput-object v5, v0, LE/v;->L:Lo/n;

    .line 240
    .line 241
    iget-object v5, v5, Lo/n;->n:Ljava/lang/String;

    .line 242
    .line 243
    invoke-static {v5, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_c

    .line 248
    .line 249
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 250
    .line 251
    iget-object v5, v5, Lo/n;->q:Ljava/util/List;

    .line 252
    .line 253
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    if-nez v5, :cond_c

    .line 258
    .line 259
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 260
    .line 261
    iget-object v5, v5, Lo/n;->q:Ljava/util/List;

    .line 262
    .line 263
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    check-cast v5, [B

    .line 268
    .line 269
    const/16 v10, 0xb

    .line 270
    .line 271
    aget-byte v10, v5, v10

    .line 272
    .line 273
    and-int/2addr v10, v7

    .line 274
    shl-int/2addr v10, v6

    .line 275
    const/16 v11, 0xa

    .line 276
    .line 277
    aget-byte v5, v5, v11

    .line 278
    .line 279
    and-int/2addr v5, v7

    .line 280
    or-int/2addr v5, v10

    .line 281
    iget-object v10, v0, LE/v;->L:Lo/n;

    .line 282
    .line 283
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v10}, Lo/n;->a()Lo/m;

    .line 287
    .line 288
    .line 289
    move-result-object v10

    .line 290
    iput v5, v10, Lo/m;->E:I

    .line 291
    .line 292
    new-instance v5, Lo/n;

    .line 293
    .line 294
    invoke-direct {v5, v10}, Lo/n;-><init>(Lo/m;)V

    .line 295
    .line 296
    .line 297
    iput-object v5, v0, LE/v;->L:Lo/n;

    .line 298
    .line 299
    :cond_c
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 300
    .line 301
    invoke-virtual {v0, v5, v8}, LE/v;->b0(Lo/n;Landroid/media/MediaFormat;)V

    .line 302
    .line 303
    .line 304
    iput-boolean v2, v0, LE/v;->D0:Z

    .line 305
    .line 306
    :cond_d
    invoke-virtual {v3}, Lu/f;->k()V

    .line 307
    .line 308
    .line 309
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 310
    .line 311
    if-eqz v5, :cond_1d

    .line 312
    .line 313
    iget-object v5, v5, Lo/n;->n:Ljava/lang/String;

    .line 314
    .line 315
    invoke-static {v5, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    if-eqz v5, :cond_1d

    .line 320
    .line 321
    const/high16 v5, 0x10000000

    .line 322
    .line 323
    invoke-virtual {v3, v5}, Ls/d;->g(I)Z

    .line 324
    .line 325
    .line 326
    move-result v5

    .line 327
    if-eqz v5, :cond_e

    .line 328
    .line 329
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 330
    .line 331
    iput-object v5, v3, Lu/f;->l:Lo/n;

    .line 332
    .line 333
    invoke-virtual {v0, v3}, LE/v;->S(Lu/f;)V

    .line 334
    .line 335
    .line 336
    :cond_e
    iget-wide v9, v0, Lv/f;->u:J

    .line 337
    .line 338
    iget-wide v11, v3, Lu/f;->p:J

    .line 339
    .line 340
    sub-long/2addr v9, v11

    .line 341
    const-wide/32 v11, 0x13880

    .line 342
    .line 343
    .line 344
    cmp-long v5, v9, v11

    .line 345
    .line 346
    if-gtz v5, :cond_1d

    .line 347
    .line 348
    iget-object v5, v0, LE/v;->L:Lo/n;

    .line 349
    .line 350
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    iget-object v5, v5, Lo/n;->q:Ljava/util/List;

    .line 354
    .line 355
    iget-object v9, v0, LE/v;->J:Lx/z;

    .line 356
    .line 357
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    iget-object v10, v3, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 361
    .line 362
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 363
    .line 364
    .line 365
    iget-object v10, v3, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 366
    .line 367
    invoke-virtual {v10}, Ljava/nio/Buffer;->limit()I

    .line 368
    .line 369
    .line 370
    move-result v10

    .line 371
    iget-object v11, v3, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 372
    .line 373
    invoke-virtual {v11}, Ljava/nio/Buffer;->position()I

    .line 374
    .line 375
    .line 376
    move-result v11

    .line 377
    sub-int/2addr v10, v11

    .line 378
    if-nez v10, :cond_f

    .line 379
    .line 380
    goto/16 :goto_10

    .line 381
    .line 382
    :cond_f
    iget v10, v9, Lx/z;->b:I

    .line 383
    .line 384
    const/4 v11, 0x2

    .line 385
    if-ne v10, v11, :cond_11

    .line 386
    .line 387
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 388
    .line 389
    .line 390
    move-result v10

    .line 391
    const/4 v12, 0x1

    .line 392
    if-eq v10, v12, :cond_10

    .line 393
    .line 394
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 395
    .line 396
    .line 397
    move-result v10

    .line 398
    const/4 v12, 0x3

    .line 399
    if-ne v10, v12, :cond_11

    .line 400
    .line 401
    :cond_10
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v5

    .line 405
    move-object v8, v5

    .line 406
    check-cast v8, [B

    .line 407
    .line 408
    :cond_11
    iget-object v5, v3, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 409
    .line 410
    invoke-virtual {v5}, Ljava/nio/Buffer;->position()I

    .line 411
    .line 412
    .line 413
    move-result v10

    .line 414
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    .line 415
    .line 416
    .line 417
    move-result v12

    .line 418
    sub-int v13, v12, v10

    .line 419
    .line 420
    add-int/lit16 v14, v13, 0xff

    .line 421
    .line 422
    div-int/2addr v14, v7

    .line 423
    add-int/lit8 v16, v14, 0x1b

    .line 424
    .line 425
    add-int v16, v16, v13

    .line 426
    .line 427
    iget v4, v9, Lx/z;->b:I

    .line 428
    .line 429
    if-ne v4, v11, :cond_13

    .line 430
    .line 431
    if-eqz v8, :cond_12

    .line 432
    .line 433
    array-length v4, v8

    .line 434
    add-int/lit8 v4, v4, 0x1c

    .line 435
    .line 436
    goto :goto_3

    .line 437
    :cond_12
    const/16 v4, 0x2f

    .line 438
    .line 439
    :goto_3
    add-int/lit8 v18, v4, 0x2c

    .line 440
    .line 441
    add-int v16, v18, v16

    .line 442
    .line 443
    :goto_4
    move/from16 p1, v6

    .line 444
    .line 445
    move/from16 v6, v16

    .line 446
    .line 447
    goto :goto_5

    .line 448
    :cond_13
    move v4, v2

    .line 449
    goto :goto_4

    .line 450
    :goto_5
    iget-object v7, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 451
    .line 452
    invoke-virtual {v7}, Ljava/nio/Buffer;->capacity()I

    .line 453
    .line 454
    .line 455
    move-result v7

    .line 456
    if-ge v7, v6, :cond_14

    .line 457
    .line 458
    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    sget-object v7, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 463
    .line 464
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    iput-object v6, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 469
    .line 470
    goto :goto_6

    .line 471
    :cond_14
    iget-object v6, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 472
    .line 473
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    .line 474
    .line 475
    .line 476
    :goto_6
    iget-object v6, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 477
    .line 478
    iget v7, v9, Lx/z;->b:I

    .line 479
    .line 480
    if-ne v7, v11, :cond_17

    .line 481
    .line 482
    if-eqz v8, :cond_16

    .line 483
    .line 484
    const/16 v22, 0x1

    .line 485
    .line 486
    const/16 v23, 0x1

    .line 487
    .line 488
    const-wide/16 v19, 0x0

    .line 489
    .line 490
    const/16 v21, 0x0

    .line 491
    .line 492
    move-object/from16 v18, v6

    .line 493
    .line 494
    invoke-static/range {v18 .. v23}, Lx/z;->a(Ljava/nio/ByteBuffer;JIIZ)V

    .line 495
    .line 496
    .line 497
    array-length v7, v8

    .line 498
    move/from16 p4, v12

    .line 499
    .line 500
    int-to-long v11, v7

    .line 501
    shr-long v18, v11, p1

    .line 502
    .line 503
    const-wide/16 v20, 0x0

    .line 504
    .line 505
    cmp-long v7, v18, v20

    .line 506
    .line 507
    if-nez v7, :cond_15

    .line 508
    .line 509
    const/4 v7, 0x1

    .line 510
    goto :goto_7

    .line 511
    :cond_15
    const/4 v7, 0x0

    .line 512
    :goto_7
    const-string v2, "out of range: %s"

    .line 513
    .line 514
    invoke-static {v7, v2, v11, v12}, La/a;->c(ZLjava/lang/String;J)V

    .line 515
    .line 516
    .line 517
    long-to-int v2, v11

    .line 518
    int-to-byte v2, v2

    .line 519
    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 523
    .line 524
    .line 525
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 526
    .line 527
    .line 528
    move-result-object v2

    .line 529
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 530
    .line 531
    .line 532
    move-result v7

    .line 533
    array-length v11, v8

    .line 534
    add-int/lit8 v11, v11, 0x1c

    .line 535
    .line 536
    const/4 v12, 0x0

    .line 537
    invoke-static {v7, v11, v12, v2}, Lr/w;->l(III[B)I

    .line 538
    .line 539
    .line 540
    move-result v2

    .line 541
    const/16 v7, 0x16

    .line 542
    .line 543
    invoke-virtual {v6, v7, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 544
    .line 545
    .line 546
    array-length v2, v8

    .line 547
    add-int/lit8 v2, v2, 0x1c

    .line 548
    .line 549
    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 550
    .line 551
    .line 552
    goto :goto_8

    .line 553
    :cond_16
    move/from16 p4, v12

    .line 554
    .line 555
    sget-object v2, Lx/z;->d:[B

    .line 556
    .line 557
    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 558
    .line 559
    .line 560
    :goto_8
    sget-object v2, Lx/z;->e:[B

    .line 561
    .line 562
    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 563
    .line 564
    .line 565
    :goto_9
    const/4 v2, 0x0

    .line 566
    goto :goto_a

    .line 567
    :cond_17
    move/from16 p4, v12

    .line 568
    .line 569
    goto :goto_9

    .line 570
    :goto_a
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->get(I)B

    .line 571
    .line 572
    .line 573
    move-result v7

    .line 574
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    .line 575
    .line 576
    .line 577
    move-result v2

    .line 578
    const/4 v12, 0x1

    .line 579
    if-le v2, v12, :cond_18

    .line 580
    .line 581
    invoke-virtual {v5, v12}, Ljava/nio/ByteBuffer;->get(I)B

    .line 582
    .line 583
    .line 584
    move-result v2

    .line 585
    goto :goto_b

    .line 586
    :cond_18
    const/4 v2, 0x0

    .line 587
    :goto_b
    invoke-static {v7, v2}, LT/b;->l(BB)J

    .line 588
    .line 589
    .line 590
    move-result-wide v7

    .line 591
    const-wide/32 v11, 0xbb80

    .line 592
    .line 593
    .line 594
    mul-long/2addr v7, v11

    .line 595
    const-wide/32 v11, 0xf4240

    .line 596
    .line 597
    .line 598
    div-long/2addr v7, v11

    .line 599
    long-to-int v2, v7

    .line 600
    iget v7, v9, Lx/z;->c:I

    .line 601
    .line 602
    add-int/2addr v7, v2

    .line 603
    iput v7, v9, Lx/z;->c:I

    .line 604
    .line 605
    int-to-long v7, v7

    .line 606
    iget v2, v9, Lx/z;->b:I

    .line 607
    .line 608
    const/16 v23, 0x0

    .line 609
    .line 610
    move/from16 v21, v2

    .line 611
    .line 612
    move-object/from16 v18, v6

    .line 613
    .line 614
    move-wide/from16 v19, v7

    .line 615
    .line 616
    move/from16 v22, v14

    .line 617
    .line 618
    invoke-static/range {v18 .. v23}, Lx/z;->a(Ljava/nio/ByteBuffer;JIIZ)V

    .line 619
    .line 620
    .line 621
    const/4 v2, 0x0

    .line 622
    :goto_c
    if-ge v2, v14, :cond_1a

    .line 623
    .line 624
    const/16 v7, 0xff

    .line 625
    .line 626
    if-lt v13, v7, :cond_19

    .line 627
    .line 628
    const/4 v8, -0x1

    .line 629
    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 630
    .line 631
    .line 632
    add-int/lit16 v8, v13, -0xff

    .line 633
    .line 634
    move v13, v8

    .line 635
    goto :goto_d

    .line 636
    :cond_19
    int-to-byte v8, v13

    .line 637
    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 638
    .line 639
    .line 640
    const/4 v13, 0x0

    .line 641
    :goto_d
    add-int/lit8 v2, v2, 0x1

    .line 642
    .line 643
    goto :goto_c

    .line 644
    :cond_1a
    move/from16 v2, p4

    .line 645
    .line 646
    :goto_e
    if-ge v10, v2, :cond_1b

    .line 647
    .line 648
    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->get(I)B

    .line 649
    .line 650
    .line 651
    move-result v7

    .line 652
    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 653
    .line 654
    .line 655
    add-int/lit8 v10, v10, 0x1

    .line 656
    .line 657
    goto :goto_e

    .line 658
    :cond_1b
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    .line 659
    .line 660
    .line 661
    move-result v2

    .line 662
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 663
    .line 664
    .line 665
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 666
    .line 667
    .line 668
    iget v2, v9, Lx/z;->b:I

    .line 669
    .line 670
    const/4 v5, 0x2

    .line 671
    if-ne v2, v5, :cond_1c

    .line 672
    .line 673
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 674
    .line 675
    .line 676
    move-result-object v2

    .line 677
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 678
    .line 679
    .line 680
    move-result v5

    .line 681
    add-int/2addr v5, v4

    .line 682
    add-int/lit8 v5, v5, 0x2c

    .line 683
    .line 684
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 685
    .line 686
    .line 687
    move-result v7

    .line 688
    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    .line 689
    .line 690
    .line 691
    move-result v8

    .line 692
    sub-int/2addr v7, v8

    .line 693
    const/4 v12, 0x0

    .line 694
    invoke-static {v5, v7, v12, v2}, Lr/w;->l(III[B)I

    .line 695
    .line 696
    .line 697
    move-result v2

    .line 698
    add-int/lit8 v4, v4, 0x42

    .line 699
    .line 700
    invoke-virtual {v6, v4, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 701
    .line 702
    .line 703
    goto :goto_f

    .line 704
    :cond_1c
    const/4 v12, 0x0

    .line 705
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    .line 706
    .line 707
    .line 708
    move-result-object v2

    .line 709
    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    .line 710
    .line 711
    .line 712
    move-result v4

    .line 713
    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    .line 714
    .line 715
    .line 716
    move-result v5

    .line 717
    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    .line 718
    .line 719
    .line 720
    move-result v7

    .line 721
    sub-int/2addr v5, v7

    .line 722
    invoke-static {v4, v5, v12, v2}, Lr/w;->l(III[B)I

    .line 723
    .line 724
    .line 725
    move-result v2

    .line 726
    const/16 v7, 0x16

    .line 727
    .line 728
    invoke-virtual {v6, v7, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    .line 729
    .line 730
    .line 731
    :goto_f
    iget v2, v9, Lx/z;->b:I

    .line 732
    .line 733
    const/16 v17, 0x1

    .line 734
    .line 735
    add-int/lit8 v2, v2, 0x1

    .line 736
    .line 737
    iput v2, v9, Lx/z;->b:I

    .line 738
    .line 739
    iput-object v6, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 740
    .line 741
    invoke-virtual {v3}, Lu/f;->h()V

    .line 742
    .line 743
    .line 744
    iget-object v2, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 745
    .line 746
    invoke-virtual {v2}, Ljava/nio/Buffer;->remaining()I

    .line 747
    .line 748
    .line 749
    move-result v2

    .line 750
    invoke-virtual {v3, v2}, Lu/f;->j(I)V

    .line 751
    .line 752
    .line 753
    iget-object v2, v3, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 754
    .line 755
    iget-object v4, v9, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 756
    .line 757
    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    .line 758
    .line 759
    .line 760
    invoke-virtual {v3}, Lu/f;->k()V

    .line 761
    .line 762
    .line 763
    :cond_1d
    :goto_10
    invoke-virtual {v15}, LE/i;->m()Z

    .line 764
    .line 765
    .line 766
    move-result v2

    .line 767
    if-nez v2, :cond_1e

    .line 768
    .line 769
    goto :goto_11

    .line 770
    :cond_1e
    iget-wide v4, v0, Lv/f;->u:J

    .line 771
    .line 772
    iget-wide v6, v15, LE/i;->s:J

    .line 773
    .line 774
    invoke-virtual {v0, v4, v5, v6, v7}, LE/v;->U(JJ)Z

    .line 775
    .line 776
    .line 777
    move-result v2

    .line 778
    iget-wide v6, v3, Lu/f;->p:J

    .line 779
    .line 780
    invoke-virtual {v0, v4, v5, v6, v7}, LE/v;->U(JJ)Z

    .line 781
    .line 782
    .line 783
    move-result v4

    .line 784
    if-ne v2, v4, :cond_1f

    .line 785
    .line 786
    :goto_11
    invoke-virtual {v15, v3}, LE/i;->l(Lu/f;)Z

    .line 787
    .line 788
    .line 789
    move-result v2

    .line 790
    if-nez v2, :cond_20

    .line 791
    .line 792
    :cond_1f
    const/4 v12, 0x1

    .line 793
    goto :goto_12

    .line 794
    :cond_20
    const/4 v2, 0x0

    .line 795
    goto/16 :goto_2

    .line 796
    .line 797
    :goto_12
    iput-boolean v12, v0, LE/v;->q0:Z

    .line 798
    .line 799
    goto :goto_13

    .line 800
    :cond_21
    invoke-virtual {v0, v1}, LE/v;->a0(Ll1/n;)Lv/h;

    .line 801
    .line 802
    .line 803
    :cond_22
    :goto_13
    invoke-virtual {v15}, LE/i;->m()Z

    .line 804
    .line 805
    .line 806
    move-result v1

    .line 807
    if-eqz v1, :cond_23

    .line 808
    .line 809
    invoke-virtual {v15}, Lu/f;->k()V

    .line 810
    .line 811
    .line 812
    :cond_23
    invoke-virtual {v15}, LE/i;->m()Z

    .line 813
    .line 814
    .line 815
    move-result v1

    .line 816
    if-nez v1, :cond_4

    .line 817
    .line 818
    iget-boolean v1, v0, LE/v;->B0:Z

    .line 819
    .line 820
    if-nez v1, :cond_4

    .line 821
    .line 822
    iget-boolean v1, v0, LE/v;->r0:Z

    .line 823
    .line 824
    if-eqz v1, :cond_0

    .line 825
    .line 826
    goto/16 :goto_1

    .line 827
    .line 828
    :goto_14
    return v16

    .line 829
    :goto_15
    return v17
.end method

.method public abstract E(LE/q;Lo/n;Lo/n;)Lv/h;
.end method

.method public F(Ljava/lang/IllegalStateException;LE/q;)LE/p;
    .locals 1

    .line 1
    new-instance v0, LE/p;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LE/p;-><init>(Ljava/lang/IllegalStateException;LE/q;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final G()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LE/v;->r0:Z

    .line 3
    .line 4
    iget-object v1, p0, LE/v;->G:LE/i;

    .line 5
    .line 6
    invoke-virtual {v1}, LE/i;->h()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LE/v;->F:Lu/f;

    .line 10
    .line 11
    invoke-virtual {v1}, Lu/f;->h()V

    .line 12
    .line 13
    .line 14
    iput-boolean v0, p0, LE/v;->q0:Z

    .line 15
    .line 16
    iput-boolean v0, p0, LE/v;->p0:Z

    .line 17
    .line 18
    iget-object v1, p0, LE/v;->J:Lx/z;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    sget-object v2, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 24
    .line 25
    iput-object v2, v1, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    iput v0, v1, Lx/z;->c:I

    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    iput v0, v1, Lx/z;->b:I

    .line 31
    .line 32
    return-void
.end method

.method public final H()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LE/v;->w0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iput v1, p0, LE/v;->u0:I

    .line 7
    .line 8
    iget-boolean v0, p0, LE/v;->d0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x3

    .line 13
    iput v0, p0, LE/v;->v0:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x2

    .line 18
    iput v0, p0, LE/v;->v0:I

    .line 19
    .line 20
    return v1

    .line 21
    :cond_1
    invoke-virtual {p0}, LE/v;->v0()V

    .line 22
    .line 23
    .line 24
    return v1
.end method

.method public final I(JJ)Z
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v5, v0, LE/v;->T:LE/n;

    .line 4
    .line 5
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget v1, v0, LE/v;->l0:I

    .line 9
    .line 10
    const/4 v15, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v3, v0, LE/v;->H:Landroid/media/MediaCodec$BufferInfo;

    .line 13
    .line 14
    if-ltz v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :cond_0
    iget-boolean v1, v0, LE/v;->e0:Z

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-boolean v1, v0, LE/v;->x0:Z

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    :try_start_0
    invoke-interface {v5, v3}, LE/n;->d(Landroid/media/MediaCodec$BufferInfo;)I

    .line 27
    .line 28
    .line 29
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    goto :goto_0

    .line 31
    :catch_0
    invoke-virtual {v0}, LE/v;->h0()V

    .line 32
    .line 33
    .line 34
    iget-boolean v1, v0, LE/v;->C0:Z

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, LE/v;->k0()V

    .line 39
    .line 40
    .line 41
    :cond_1
    move/from16 v16, v2

    .line 42
    .line 43
    goto/16 :goto_6

    .line 44
    .line 45
    :cond_2
    invoke-interface {v5, v3}, LE/n;->d(Landroid/media/MediaCodec$BufferInfo;)I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    :goto_0
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    if-gez v1, :cond_7

    .line 55
    .line 56
    const/4 v3, -0x2

    .line 57
    if-ne v1, v3, :cond_4

    .line 58
    .line 59
    iput-boolean v15, v0, LE/v;->y0:Z

    .line 60
    .line 61
    iget-object v1, v0, LE/v;->T:LE/n;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    invoke-interface {v1}, LE/n;->x()Landroid/media/MediaFormat;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget v2, v0, LE/v;->b0:I

    .line 71
    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    const-string v2, "width"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const/16 v3, 0x20

    .line 81
    .line 82
    if-ne v2, v3, :cond_3

    .line 83
    .line 84
    const-string v2, "height"

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-ne v2, v3, :cond_3

    .line 91
    .line 92
    iput-boolean v15, v0, LE/v;->g0:Z

    .line 93
    .line 94
    return v15

    .line 95
    :cond_3
    iput-object v1, v0, LE/v;->V:Landroid/media/MediaFormat;

    .line 96
    .line 97
    iput-boolean v15, v0, LE/v;->W:Z

    .line 98
    .line 99
    return v15

    .line 100
    :cond_4
    iget-boolean v1, v0, LE/v;->h0:Z

    .line 101
    .line 102
    if-eqz v1, :cond_6

    .line 103
    .line 104
    iget-boolean v1, v0, LE/v;->B0:Z

    .line 105
    .line 106
    if-nez v1, :cond_5

    .line 107
    .line 108
    iget v1, v0, LE/v;->u0:I

    .line 109
    .line 110
    const/4 v3, 0x2

    .line 111
    if-ne v1, v3, :cond_6

    .line 112
    .line 113
    :cond_5
    invoke-virtual {v0}, LE/v;->h0()V

    .line 114
    .line 115
    .line 116
    :cond_6
    iget-wide v3, v0, LE/v;->i0:J

    .line 117
    .line 118
    cmp-long v1, v3, v6

    .line 119
    .line 120
    if-eqz v1, :cond_1

    .line 121
    .line 122
    const-wide/16 v5, 0x64

    .line 123
    .line 124
    add-long/2addr v3, v5

    .line 125
    iget-object v1, v0, Lv/f;->p:Lr/q;

    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    .line 129
    .line 130
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 131
    .line 132
    .line 133
    move-result-wide v5

    .line 134
    cmp-long v1, v3, v5

    .line 135
    .line 136
    if-gez v1, :cond_1

    .line 137
    .line 138
    invoke-virtual {v0}, LE/v;->h0()V

    .line 139
    .line 140
    .line 141
    return v2

    .line 142
    :cond_7
    iget-boolean v4, v0, LE/v;->g0:Z

    .line 143
    .line 144
    if-eqz v4, :cond_8

    .line 145
    .line 146
    iput-boolean v2, v0, LE/v;->g0:Z

    .line 147
    .line 148
    invoke-interface {v5, v1}, LE/n;->f(I)V

    .line 149
    .line 150
    .line 151
    return v15

    .line 152
    :cond_8
    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 153
    .line 154
    if-nez v4, :cond_9

    .line 155
    .line 156
    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 157
    .line 158
    and-int/lit8 v4, v4, 0x4

    .line 159
    .line 160
    if-eqz v4, :cond_9

    .line 161
    .line 162
    invoke-virtual {v0}, LE/v;->h0()V

    .line 163
    .line 164
    .line 165
    return v2

    .line 166
    :cond_9
    iput v1, v0, LE/v;->l0:I

    .line 167
    .line 168
    invoke-interface {v5, v1}, LE/n;->D(I)Ljava/nio/ByteBuffer;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    iput-object v1, v0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 173
    .line 174
    if-eqz v1, :cond_a

    .line 175
    .line 176
    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 177
    .line 178
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 179
    .line 180
    .line 181
    iget-object v1, v0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 182
    .line 183
    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 184
    .line 185
    iget v8, v3, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 186
    .line 187
    add-int/2addr v4, v8

    .line 188
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 189
    .line 190
    .line 191
    :cond_a
    iget-wide v8, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 192
    .line 193
    iget-wide v10, v0, Lv/f;->u:J

    .line 194
    .line 195
    cmp-long v1, v8, v10

    .line 196
    .line 197
    if-gez v1, :cond_b

    .line 198
    .line 199
    move v1, v15

    .line 200
    goto :goto_1

    .line 201
    :cond_b
    move v1, v2

    .line 202
    :goto_1
    iput-boolean v1, v0, LE/v;->n0:Z

    .line 203
    .line 204
    iget-wide v10, v0, LE/v;->A0:J

    .line 205
    .line 206
    cmp-long v1, v10, v6

    .line 207
    .line 208
    if-eqz v1, :cond_c

    .line 209
    .line 210
    cmp-long v1, v10, v8

    .line 211
    .line 212
    if-gtz v1, :cond_c

    .line 213
    .line 214
    move v1, v15

    .line 215
    goto :goto_2

    .line 216
    :cond_c
    move v1, v2

    .line 217
    :goto_2
    iput-boolean v1, v0, LE/v;->o0:Z

    .line 218
    .line 219
    invoke-virtual {v0, v8, v9}, LE/v;->w0(J)V

    .line 220
    .line 221
    .line 222
    :goto_3
    iget-boolean v1, v0, LE/v;->e0:Z

    .line 223
    .line 224
    if-eqz v1, :cond_d

    .line 225
    .line 226
    iget-boolean v1, v0, LE/v;->x0:Z

    .line 227
    .line 228
    if-eqz v1, :cond_d

    .line 229
    .line 230
    :try_start_1
    iget-object v6, v0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 231
    .line 232
    iget v7, v0, LE/v;->l0:I

    .line 233
    .line 234
    iget v8, v3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 235
    .line 236
    iget-wide v10, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 237
    .line 238
    iget-boolean v12, v0, LE/v;->n0:Z

    .line 239
    .line 240
    iget-boolean v13, v0, LE/v;->o0:Z

    .line 241
    .line 242
    iget-object v14, v0, LE/v;->L:Lo/n;

    .line 243
    .line 244
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 245
    .line 246
    .line 247
    const/4 v9, 0x1

    .line 248
    move/from16 v16, v2

    .line 249
    .line 250
    move/from16 v17, v15

    .line 251
    .line 252
    move-wide/from16 v1, p1

    .line 253
    .line 254
    move-object v15, v3

    .line 255
    move-wide/from16 v3, p3

    .line 256
    .line 257
    :try_start_2
    invoke-virtual/range {v0 .. v14}, LE/v;->i0(JJLE/n;Ljava/nio/ByteBuffer;IIIJZZLo/n;)Z

    .line 258
    .line 259
    .line 260
    move-result v1
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    .line 261
    goto :goto_4

    .line 262
    :catch_1
    move/from16 v16, v2

    .line 263
    .line 264
    :catch_2
    invoke-virtual {v0}, LE/v;->h0()V

    .line 265
    .line 266
    .line 267
    iget-boolean v1, v0, LE/v;->C0:Z

    .line 268
    .line 269
    if-eqz v1, :cond_11

    .line 270
    .line 271
    invoke-virtual {v0}, LE/v;->k0()V

    .line 272
    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_d
    move/from16 v16, v2

    .line 276
    .line 277
    move/from16 v17, v15

    .line 278
    .line 279
    move-object v15, v3

    .line 280
    iget-object v6, v0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 281
    .line 282
    iget v7, v0, LE/v;->l0:I

    .line 283
    .line 284
    iget v8, v15, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 285
    .line 286
    iget-wide v10, v15, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 287
    .line 288
    iget-boolean v12, v0, LE/v;->n0:Z

    .line 289
    .line 290
    iget-boolean v13, v0, LE/v;->o0:Z

    .line 291
    .line 292
    iget-object v14, v0, LE/v;->L:Lo/n;

    .line 293
    .line 294
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    const/4 v9, 0x1

    .line 298
    move-wide/from16 v1, p1

    .line 299
    .line 300
    move-wide/from16 v3, p3

    .line 301
    .line 302
    invoke-virtual/range {v0 .. v14}, LE/v;->i0(JJLE/n;Ljava/nio/ByteBuffer;IIIJZZLo/n;)Z

    .line 303
    .line 304
    .line 305
    move-result v1

    .line 306
    :goto_4
    if-eqz v1, :cond_11

    .line 307
    .line 308
    iget-wide v1, v15, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 309
    .line 310
    invoke-virtual {v0, v1, v2}, LE/v;->d0(J)V

    .line 311
    .line 312
    .line 313
    iget v1, v15, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 314
    .line 315
    and-int/lit8 v1, v1, 0x4

    .line 316
    .line 317
    if-eqz v1, :cond_e

    .line 318
    .line 319
    move/from16 v2, v17

    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_e
    move/from16 v2, v16

    .line 323
    .line 324
    :goto_5
    if-nez v2, :cond_f

    .line 325
    .line 326
    iget-boolean v1, v0, LE/v;->x0:Z

    .line 327
    .line 328
    if-eqz v1, :cond_f

    .line 329
    .line 330
    iget-boolean v1, v0, LE/v;->o0:Z

    .line 331
    .line 332
    if-eqz v1, :cond_f

    .line 333
    .line 334
    iget-object v1, v0, Lv/f;->p:Lr/q;

    .line 335
    .line 336
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 337
    .line 338
    .line 339
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 340
    .line 341
    .line 342
    move-result-wide v3

    .line 343
    iput-wide v3, v0, LE/v;->i0:J

    .line 344
    .line 345
    :cond_f
    const/4 v1, -0x1

    .line 346
    iput v1, v0, LE/v;->l0:I

    .line 347
    .line 348
    const/4 v1, 0x0

    .line 349
    iput-object v1, v0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 350
    .line 351
    if-nez v2, :cond_10

    .line 352
    .line 353
    return v17

    .line 354
    :cond_10
    invoke-virtual {v0}, LE/v;->h0()V

    .line 355
    .line 356
    .line 357
    :cond_11
    :goto_6
    return v16
.end method

.method public final J()Z
    .locals 14

    .line 1
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    if-eqz v0, :cond_1b

    .line 5
    .line 6
    iget v1, p0, LE/v;->u0:I

    .line 7
    .line 8
    const/4 v7, 0x2

    .line 9
    if-eq v1, v7, :cond_1b

    .line 10
    .line 11
    iget-boolean v1, p0, LE/v;->B0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_5

    .line 16
    .line 17
    :cond_0
    iget v1, p0, LE/v;->k0:I

    .line 18
    .line 19
    iget-object v8, p0, LE/v;->E:Lu/f;

    .line 20
    .line 21
    if-gez v1, :cond_2

    .line 22
    .line 23
    invoke-interface {v0}, LE/n;->H()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iput v1, p0, LE/v;->k0:I

    .line 28
    .line 29
    if-gez v1, :cond_1

    .line 30
    .line 31
    goto/16 :goto_5

    .line 32
    .line 33
    :cond_1
    invoke-interface {v0, v1}, LE/n;->A(I)Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 38
    .line 39
    invoke-virtual {v8}, Lu/f;->h()V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget v1, p0, LE/v;->u0:I

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v10, -0x1

    .line 46
    const/4 v11, 0x1

    .line 47
    if-ne v1, v11, :cond_4

    .line 48
    .line 49
    iget-boolean v1, p0, LE/v;->h0:Z

    .line 50
    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iput-boolean v11, p0, LE/v;->x0:Z

    .line 55
    .line 56
    iget v1, p0, LE/v;->k0:I

    .line 57
    .line 58
    const-wide/16 v3, 0x0

    .line 59
    .line 60
    const/4 v5, 0x4

    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-interface/range {v0 .. v5}, LE/n;->c(IIJI)V

    .line 63
    .line 64
    .line 65
    iput v10, p0, LE/v;->k0:I

    .line 66
    .line 67
    iput-object v9, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 68
    .line 69
    :goto_0
    iput v7, p0, LE/v;->u0:I

    .line 70
    .line 71
    return v6

    .line 72
    :cond_4
    iget-boolean v1, p0, LE/v;->f0:Z

    .line 73
    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    iput-boolean v6, p0, LE/v;->f0:Z

    .line 77
    .line 78
    iget-object v1, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    sget-object v2, LE/v;->K0:[B

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 86
    .line 87
    .line 88
    iget v1, p0, LE/v;->k0:I

    .line 89
    .line 90
    const-wide/16 v3, 0x0

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    const/16 v2, 0x26

    .line 94
    .line 95
    invoke-interface/range {v0 .. v5}, LE/n;->c(IIJI)V

    .line 96
    .line 97
    .line 98
    iput v10, p0, LE/v;->k0:I

    .line 99
    .line 100
    iput-object v9, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 101
    .line 102
    iput-boolean v11, p0, LE/v;->w0:Z

    .line 103
    .line 104
    return v11

    .line 105
    :cond_5
    iget v1, p0, LE/v;->t0:I

    .line 106
    .line 107
    if-ne v1, v11, :cond_7

    .line 108
    .line 109
    move v1, v6

    .line 110
    :goto_1
    iget-object v2, p0, LE/v;->U:Lo/n;

    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    iget-object v2, v2, Lo/n;->q:Ljava/util/List;

    .line 116
    .line 117
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 118
    .line 119
    .line 120
    move-result v2

    .line 121
    if-ge v1, v2, :cond_6

    .line 122
    .line 123
    iget-object v2, p0, LE/v;->U:Lo/n;

    .line 124
    .line 125
    iget-object v2, v2, Lo/n;->q:Ljava/util/List;

    .line 126
    .line 127
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    check-cast v2, [B

    .line 132
    .line 133
    iget-object v3, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v3, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 139
    .line 140
    .line 141
    add-int/lit8 v1, v1, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_6
    iput v7, p0, LE/v;->t0:I

    .line 145
    .line 146
    :cond_7
    iget-object v1, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Ljava/nio/Buffer;->position()I

    .line 152
    .line 153
    .line 154
    move-result v1

    .line 155
    iget-object v2, p0, Lv/f;->l:Ll1/n;

    .line 156
    .line 157
    invoke-virtual {v2}, Ll1/n;->j()V

    .line 158
    .line 159
    .line 160
    :try_start_0
    invoke-virtual {p0, v2, v8, v6}, Lv/f;->w(Ll1/n;Lu/f;I)I

    .line 161
    .line 162
    .line 163
    move-result v3
    :try_end_0
    .catch Lu/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 164
    const/4 v4, -0x3

    .line 165
    if-ne v3, v4, :cond_8

    .line 166
    .line 167
    invoke-virtual {p0}, Lv/f;->k()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_1b

    .line 172
    .line 173
    iget-wide v0, p0, LE/v;->z0:J

    .line 174
    .line 175
    iput-wide v0, p0, LE/v;->A0:J

    .line 176
    .line 177
    return v6

    .line 178
    :cond_8
    const/4 v4, -0x5

    .line 179
    if-ne v3, v4, :cond_a

    .line 180
    .line 181
    iget v0, p0, LE/v;->t0:I

    .line 182
    .line 183
    if-ne v0, v7, :cond_9

    .line 184
    .line 185
    invoke-virtual {v8}, Lu/f;->h()V

    .line 186
    .line 187
    .line 188
    iput v11, p0, LE/v;->t0:I

    .line 189
    .line 190
    :cond_9
    invoke-virtual {p0, v2}, LE/v;->a0(Ll1/n;)Lv/h;

    .line 191
    .line 192
    .line 193
    return v11

    .line 194
    :cond_a
    const/4 v2, 0x4

    .line 195
    invoke-virtual {v8, v2}, Ls/d;->g(I)Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-eqz v2, :cond_e

    .line 200
    .line 201
    iget-wide v1, p0, LE/v;->z0:J

    .line 202
    .line 203
    iput-wide v1, p0, LE/v;->A0:J

    .line 204
    .line 205
    iget v1, p0, LE/v;->t0:I

    .line 206
    .line 207
    if-ne v1, v7, :cond_b

    .line 208
    .line 209
    invoke-virtual {v8}, Lu/f;->h()V

    .line 210
    .line 211
    .line 212
    iput v11, p0, LE/v;->t0:I

    .line 213
    .line 214
    :cond_b
    iput-boolean v11, p0, LE/v;->B0:Z

    .line 215
    .line 216
    iget-boolean v1, p0, LE/v;->w0:Z

    .line 217
    .line 218
    if-nez v1, :cond_c

    .line 219
    .line 220
    invoke-virtual {p0}, LE/v;->h0()V

    .line 221
    .line 222
    .line 223
    return v6

    .line 224
    :cond_c
    iget-boolean v1, p0, LE/v;->h0:Z

    .line 225
    .line 226
    if-eqz v1, :cond_d

    .line 227
    .line 228
    goto/16 :goto_5

    .line 229
    .line 230
    :cond_d
    iput-boolean v11, p0, LE/v;->x0:Z

    .line 231
    .line 232
    iget v1, p0, LE/v;->k0:I

    .line 233
    .line 234
    const-wide/16 v3, 0x0

    .line 235
    .line 236
    const/4 v5, 0x4

    .line 237
    const/4 v2, 0x0

    .line 238
    invoke-interface/range {v0 .. v5}, LE/n;->c(IIJI)V

    .line 239
    .line 240
    .line 241
    iput v10, p0, LE/v;->k0:I

    .line 242
    .line 243
    iput-object v9, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 244
    .line 245
    return v6

    .line 246
    :cond_e
    iget-boolean v2, p0, LE/v;->w0:Z

    .line 247
    .line 248
    if-nez v2, :cond_10

    .line 249
    .line 250
    invoke-virtual {v8, v11}, Ls/d;->g(I)Z

    .line 251
    .line 252
    .line 253
    move-result v2

    .line 254
    if-nez v2, :cond_10

    .line 255
    .line 256
    invoke-virtual {v8}, Lu/f;->h()V

    .line 257
    .line 258
    .line 259
    iget v0, p0, LE/v;->t0:I

    .line 260
    .line 261
    if-ne v0, v7, :cond_f

    .line 262
    .line 263
    iput v11, p0, LE/v;->t0:I

    .line 264
    .line 265
    :cond_f
    return v11

    .line 266
    :cond_10
    invoke-virtual {p0, v8}, LE/v;->r0(Lu/f;)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_11

    .line 271
    .line 272
    invoke-virtual {v8}, Lu/f;->h()V

    .line 273
    .line 274
    .line 275
    iget-object v0, p0, LE/v;->G0:Lv/g;

    .line 276
    .line 277
    iget v1, v0, Lv/g;->d:I

    .line 278
    .line 279
    add-int/2addr v1, v11

    .line 280
    iput v1, v0, Lv/g;->d:I

    .line 281
    .line 282
    return v11

    .line 283
    :cond_11
    const/high16 v2, 0x40000000    # 2.0f

    .line 284
    .line 285
    invoke-virtual {v8, v2}, Ls/d;->g(I)Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_14

    .line 290
    .line 291
    iget-object v3, v8, Lu/f;->m:Lu/b;

    .line 292
    .line 293
    if-nez v1, :cond_12

    .line 294
    .line 295
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :cond_12
    iget-object v4, v3, Lu/b;->d:[I

    .line 300
    .line 301
    if-nez v4, :cond_13

    .line 302
    .line 303
    new-array v4, v11, [I

    .line 304
    .line 305
    iput-object v4, v3, Lu/b;->d:[I

    .line 306
    .line 307
    iget-object v5, v3, Lu/b;->i:Landroid/media/MediaCodec$CryptoInfo;

    .line 308
    .line 309
    iput-object v4, v5, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    .line 310
    .line 311
    :cond_13
    iget-object v3, v3, Lu/b;->d:[I

    .line 312
    .line 313
    aget v4, v3, v6

    .line 314
    .line 315
    add-int/2addr v4, v1

    .line 316
    aput v4, v3, v6

    .line 317
    .line 318
    :cond_14
    :goto_2
    iget-wide v3, v8, Lu/f;->p:J

    .line 319
    .line 320
    iget-boolean v1, p0, LE/v;->D0:Z

    .line 321
    .line 322
    if-eqz v1, :cond_16

    .line 323
    .line 324
    iget-object v1, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 325
    .line 326
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 327
    .line 328
    .line 329
    move-result v5

    .line 330
    if-nez v5, :cond_15

    .line 331
    .line 332
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    check-cast v1, LE/u;

    .line 337
    .line 338
    iget-object v1, v1, LE/u;->d:Ln0/d;

    .line 339
    .line 340
    iget-object v5, p0, LE/v;->K:Lo/n;

    .line 341
    .line 342
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v1, v3, v4, v5}, Ln0/d;->a(JLjava/lang/Object;)V

    .line 346
    .line 347
    .line 348
    goto :goto_3

    .line 349
    :cond_15
    iget-object v1, p0, LE/v;->H0:LE/u;

    .line 350
    .line 351
    iget-object v1, v1, LE/u;->d:Ln0/d;

    .line 352
    .line 353
    iget-object v5, p0, LE/v;->K:Lo/n;

    .line 354
    .line 355
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 356
    .line 357
    .line 358
    invoke-virtual {v1, v3, v4, v5}, Ln0/d;->a(JLjava/lang/Object;)V

    .line 359
    .line 360
    .line 361
    :goto_3
    iput-boolean v6, p0, LE/v;->D0:Z

    .line 362
    .line 363
    :cond_16
    iget-wide v12, p0, LE/v;->z0:J

    .line 364
    .line 365
    invoke-static {v12, v13, v3, v4}, Ljava/lang/Math;->max(JJ)J

    .line 366
    .line 367
    .line 368
    move-result-wide v12

    .line 369
    iput-wide v12, p0, LE/v;->z0:J

    .line 370
    .line 371
    invoke-virtual {p0}, Lv/f;->k()Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-nez v1, :cond_17

    .line 376
    .line 377
    const/high16 v1, 0x20000000

    .line 378
    .line 379
    invoke-virtual {v8, v1}, Ls/d;->g(I)Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_18

    .line 384
    .line 385
    :cond_17
    iget-wide v12, p0, LE/v;->z0:J

    .line 386
    .line 387
    iput-wide v12, p0, LE/v;->A0:J

    .line 388
    .line 389
    :cond_18
    invoke-virtual {v8}, Lu/f;->k()V

    .line 390
    .line 391
    .line 392
    const/high16 v1, 0x10000000

    .line 393
    .line 394
    invoke-virtual {v8, v1}, Ls/d;->g(I)Z

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    if-eqz v1, :cond_19

    .line 399
    .line 400
    invoke-virtual {p0, v8}, LE/v;->S(Lu/f;)V

    .line 401
    .line 402
    .line 403
    :cond_19
    invoke-virtual {p0, v8}, LE/v;->f0(Lu/f;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {p0, v8}, LE/v;->N(Lu/f;)I

    .line 407
    .line 408
    .line 409
    move-result v5

    .line 410
    if-eqz v2, :cond_1a

    .line 411
    .line 412
    iget v1, p0, LE/v;->k0:I

    .line 413
    .line 414
    iget-object v2, v8, Lu/f;->m:Lu/b;

    .line 415
    .line 416
    invoke-interface/range {v0 .. v5}, LE/n;->b(ILu/b;JI)V

    .line 417
    .line 418
    .line 419
    goto :goto_4

    .line 420
    :cond_1a
    iget v1, p0, LE/v;->k0:I

    .line 421
    .line 422
    iget-object v2, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 423
    .line 424
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v2}, Ljava/nio/Buffer;->limit()I

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    invoke-interface/range {v0 .. v5}, LE/n;->c(IIJI)V

    .line 432
    .line 433
    .line 434
    :goto_4
    iput v10, p0, LE/v;->k0:I

    .line 435
    .line 436
    iput-object v9, v8, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 437
    .line 438
    iput-boolean v11, p0, LE/v;->w0:Z

    .line 439
    .line 440
    iput v6, p0, LE/v;->t0:I

    .line 441
    .line 442
    iget-object v0, p0, LE/v;->G0:Lv/g;

    .line 443
    .line 444
    iget v1, v0, Lv/g;->c:I

    .line 445
    .line 446
    add-int/2addr v1, v11

    .line 447
    iput v1, v0, Lv/g;->c:I

    .line 448
    .line 449
    return v11

    .line 450
    :catch_0
    move-exception v0

    .line 451
    invoke-virtual {p0, v0}, LE/v;->X(Ljava/lang/Exception;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {p0, v6}, LE/v;->j0(I)Z

    .line 455
    .line 456
    .line 457
    invoke-virtual {p0}, LE/v;->K()V

    .line 458
    .line 459
    .line 460
    return v11

    .line 461
    :cond_1b
    :goto_5
    return v6
.end method

.method public final K()V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 2
    .line 3
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0}, LE/n;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, LE/v;->m0()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    invoke-virtual {p0}, LE/v;->m0()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public final L()Z
    .locals 5

    .line 1
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, LE/v;->v0:I

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    const/4 v3, 0x1

    .line 11
    if-eq v0, v2, :cond_5

    .line 12
    .line 13
    iget-boolean v2, p0, LE/v;->c0:Z

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    iget-boolean v2, p0, LE/v;->y0:Z

    .line 18
    .line 19
    if-eqz v2, :cond_5

    .line 20
    .line 21
    :cond_1
    iget-boolean v2, p0, LE/v;->d0:Z

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    iget-boolean v2, p0, LE/v;->x0:Z

    .line 26
    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    const/4 v2, 0x2

    .line 31
    if-ne v0, v2, :cond_4

    .line 32
    .line 33
    sget v0, Lr/w;->a:I

    .line 34
    .line 35
    const/16 v2, 0x17

    .line 36
    .line 37
    if-lt v0, v2, :cond_3

    .line 38
    .line 39
    move v4, v3

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    move v4, v1

    .line 42
    :goto_0
    invoke-static {v4}, Lr/k;->g(Z)V

    .line 43
    .line 44
    .line 45
    if-lt v0, v2, :cond_4

    .line 46
    .line 47
    :try_start_0
    invoke-virtual {p0}, LE/v;->v0()V
    :try_end_0
    .catch Lv/m; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :catch_0
    move-exception v0

    .line 52
    const-string v1, "MediaCodecRenderer"

    .line 53
    .line 54
    const-string v2, "Failed to update the DRM session, releasing the codec instead."

    .line 55
    .line 56
    invoke-static {v1, v2, v0}, Lr/k;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, LE/v;->k0()V

    .line 60
    .line 61
    .line 62
    return v3

    .line 63
    :cond_4
    :goto_1
    invoke-virtual {p0}, LE/v;->K()V

    .line 64
    .line 65
    .line 66
    return v1

    .line 67
    :cond_5
    :goto_2
    invoke-virtual {p0}, LE/v;->k0()V

    .line 68
    .line 69
    .line 70
    return v3
.end method

.method public final M(Z)Ljava/util/List;
    .locals 4

    .line 1
    iget-object v0, p0, LE/v;->K:Lo/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LE/v;->B:LE/k;

    .line 7
    .line 8
    invoke-virtual {p0, v1, v0, p1}, LE/v;->Q(LE/k;Lo/n;Z)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, v1, v0, p1}, LE/v;->Q(LE/k;Lo/n;Z)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v2, "Drm session requires secure decoder for "

    .line 34
    .line 35
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, v0, Lo/n;->n:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, ", but no secure decoder available. Trying to proceed with "

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, "."

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const-string v1, "MediaCodecRenderer"

    .line 61
    .line 62
    invoke-static {v1, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_0
    return-object p1

    .line 66
    :cond_1
    return-object v2
.end method

.method public N(Lu/f;)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public O()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract P(F[Lo/n;)F
.end method

.method public abstract Q(LE/k;Lo/n;Z)Ljava/util/ArrayList;
.end method

.method public abstract R(LE/q;Lo/n;Landroid/media/MediaCrypto;F)LE/l;
.end method

.method public abstract S(Lu/f;)V
.end method

.method public final T(LE/q;Landroid/media/MediaCrypto;)V
    .locals 12

    .line 1
    const-string v0, "createCodec:"

    .line 2
    .line 3
    iget-object v1, p0, LE/v;->K:Lo/n;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v7, p1, LE/q;->a:Ljava/lang/String;

    .line 9
    .line 10
    sget v2, Lr/w;->a:I

    .line 11
    .line 12
    const/high16 v3, -0x40800000    # -1.0f

    .line 13
    .line 14
    const/16 v4, 0x17

    .line 15
    .line 16
    if-ge v2, v4, :cond_0

    .line 17
    .line 18
    move v5, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget v5, p0, LE/v;->S:F

    .line 21
    .line 22
    iget-object v6, p0, Lv/f;->s:[Lo/n;

    .line 23
    .line 24
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v5, v6}, LE/v;->P(F[Lo/n;)F

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    :goto_0
    iget v6, p0, LE/v;->C:F

    .line 32
    .line 33
    cmpg-float v6, v5, v6

    .line 34
    .line 35
    if-gtz v6, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v3, v5

    .line 39
    :goto_1
    invoke-virtual {p0, v1}, LE/v;->g0(Lo/n;)V

    .line 40
    .line 41
    .line 42
    iget-object v5, p0, Lv/f;->p:Lr/q;

    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 48
    .line 49
    .line 50
    move-result-wide v5

    .line 51
    invoke-virtual {p0, p1, v1, p2, v3}, LE/v;->R(LE/q;Lo/n;Landroid/media/MediaCrypto;F)LE/l;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const/16 v8, 0x1f

    .line 56
    .line 57
    if-lt v2, v8, :cond_2

    .line 58
    .line 59
    iget-object v8, p0, Lv/f;->o:Lw/j;

    .line 60
    .line 61
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v8, v8, Lw/j;->b:Lw/i;

    .line 65
    .line 66
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-object v8, v8, Lw/i;->a:Landroid/media/metrics/LogSessionId;

    .line 70
    .line 71
    invoke-static {}, LE/s;->d()Landroid/media/metrics/LogSessionId;

    .line 72
    .line 73
    .line 74
    invoke-static {v8}, Lw/g;->r(Landroid/media/metrics/LogSessionId;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-nez v9, :cond_2

    .line 79
    .line 80
    iget-object v9, p2, LE/l;->b:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v9, Landroid/media/MediaFormat;

    .line 83
    .line 84
    const-string v10, "log-session-id"

    .line 85
    .line 86
    invoke-static {v8}, LE/s;->j(Landroid/media/metrics/LogSessionId;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v9, v10, v8}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :try_start_0
    new-instance v8, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v8, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, LE/v;->A:LE/m;

    .line 109
    .line 110
    invoke-interface {v0, p2}, LE/m;->L(LE/l;)LE/n;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    iput-object p2, p0, LE/v;->T:LE/n;

    .line 115
    .line 116
    new-instance v0, LA/c;

    .line 117
    .line 118
    const/16 v8, 0x9

    .line 119
    .line 120
    invoke-direct {v0, p0, v8}, LA/c;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {p2, v0}, LE/n;->u(LA/c;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    .line 125
    .line 126
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 127
    .line 128
    .line 129
    iget-object p2, p0, Lv/f;->p:Lr/q;

    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    move p2, v3

    .line 135
    move v0, v4

    .line 136
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 137
    .line 138
    .line 139
    move-result-wide v3

    .line 140
    invoke-virtual {p1, v1}, LE/q;->d(Lo/n;)Z

    .line 141
    .line 142
    .line 143
    move-result v8

    .line 144
    if-nez v8, :cond_3

    .line 145
    .line 146
    invoke-static {v1}, Lo/n;->c(Lo/n;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 151
    .line 152
    new-instance v9, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v10, "Format exceeds selected codec\'s capabilities ["

    .line 155
    .line 156
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v8, ", "

    .line 163
    .line 164
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v8, "]"

    .line 171
    .line 172
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    const-string v9, "MediaCodecRenderer"

    .line 180
    .line 181
    invoke-static {v9, v8}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    :cond_3
    iput-object p1, p0, LE/v;->a0:LE/q;

    .line 185
    .line 186
    iput p2, p0, LE/v;->X:F

    .line 187
    .line 188
    iput-object v1, p0, LE/v;->U:Lo/n;

    .line 189
    .line 190
    const/4 p2, 0x2

    .line 191
    const/16 v1, 0x19

    .line 192
    .line 193
    const/4 v8, 0x0

    .line 194
    const/4 v9, 0x1

    .line 195
    if-gt v2, v1, :cond_5

    .line 196
    .line 197
    const-string v10, "OMX.Exynos.avc.dec.secure"

    .line 198
    .line 199
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v10

    .line 203
    if-eqz v10, :cond_5

    .line 204
    .line 205
    sget-object v10, Lr/w;->d:Ljava/lang/String;

    .line 206
    .line 207
    const-string v11, "SM-T585"

    .line 208
    .line 209
    invoke-virtual {v10, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 210
    .line 211
    .line 212
    move-result v11

    .line 213
    if-nez v11, :cond_4

    .line 214
    .line 215
    const-string v11, "SM-A510"

    .line 216
    .line 217
    invoke-virtual {v10, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 218
    .line 219
    .line 220
    move-result v11

    .line 221
    if-nez v11, :cond_4

    .line 222
    .line 223
    const-string v11, "SM-A520"

    .line 224
    .line 225
    invoke-virtual {v10, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    if-nez v11, :cond_4

    .line 230
    .line 231
    const-string v11, "SM-J700"

    .line 232
    .line 233
    invoke-virtual {v10, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 234
    .line 235
    .line 236
    move-result v10

    .line 237
    if-eqz v10, :cond_5

    .line 238
    .line 239
    :cond_4
    move v10, p2

    .line 240
    goto :goto_2

    .line 241
    :cond_5
    const/16 v10, 0x18

    .line 242
    .line 243
    if-ge v2, v10, :cond_8

    .line 244
    .line 245
    const-string v10, "OMX.Nvidia.h264.decode"

    .line 246
    .line 247
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    if-nez v10, :cond_6

    .line 252
    .line 253
    const-string v10, "OMX.Nvidia.h264.decode.secure"

    .line 254
    .line 255
    invoke-virtual {v10, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v10

    .line 259
    if-eqz v10, :cond_8

    .line 260
    .line 261
    :cond_6
    sget-object v10, Lr/w;->b:Ljava/lang/String;

    .line 262
    .line 263
    const-string v11, "flounder"

    .line 264
    .line 265
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v11

    .line 269
    if-nez v11, :cond_7

    .line 270
    .line 271
    const-string v11, "flounder_lte"

    .line 272
    .line 273
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v11

    .line 277
    if-nez v11, :cond_7

    .line 278
    .line 279
    const-string v11, "grouper"

    .line 280
    .line 281
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result v11

    .line 285
    if-nez v11, :cond_7

    .line 286
    .line 287
    const-string v11, "tilapia"

    .line 288
    .line 289
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v10

    .line 293
    if-eqz v10, :cond_8

    .line 294
    .line 295
    :cond_7
    move v10, v9

    .line 296
    goto :goto_2

    .line 297
    :cond_8
    move v10, v8

    .line 298
    :goto_2
    iput v10, p0, LE/v;->b0:I

    .line 299
    .line 300
    const/16 v10, 0x1d

    .line 301
    .line 302
    if-ne v2, v10, :cond_9

    .line 303
    .line 304
    const-string v11, "c2.android.aac.decoder"

    .line 305
    .line 306
    invoke-virtual {v11, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v11

    .line 310
    if-eqz v11, :cond_9

    .line 311
    .line 312
    move v11, v9

    .line 313
    goto :goto_3

    .line 314
    :cond_9
    move v11, v8

    .line 315
    :goto_3
    iput-boolean v11, p0, LE/v;->c0:Z

    .line 316
    .line 317
    if-gt v2, v0, :cond_a

    .line 318
    .line 319
    const-string v0, "OMX.google.vorbis.decoder"

    .line 320
    .line 321
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_a

    .line 326
    .line 327
    move v0, v9

    .line 328
    goto :goto_4

    .line 329
    :cond_a
    move v0, v8

    .line 330
    :goto_4
    iput-boolean v0, p0, LE/v;->d0:Z

    .line 331
    .line 332
    const/16 v0, 0x15

    .line 333
    .line 334
    if-ne v2, v0, :cond_b

    .line 335
    .line 336
    const-string v0, "OMX.google.aac.decoder"

    .line 337
    .line 338
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v0

    .line 342
    if-eqz v0, :cond_b

    .line 343
    .line 344
    move v0, v9

    .line 345
    goto :goto_5

    .line 346
    :cond_b
    move v0, v8

    .line 347
    :goto_5
    iput-boolean v0, p0, LE/v;->e0:Z

    .line 348
    .line 349
    iget-object v0, p1, LE/q;->a:Ljava/lang/String;

    .line 350
    .line 351
    if-gt v2, v1, :cond_c

    .line 352
    .line 353
    const-string v1, "OMX.rk.video_decoder.avc"

    .line 354
    .line 355
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-nez v1, :cond_f

    .line 360
    .line 361
    :cond_c
    if-gt v2, v10, :cond_d

    .line 362
    .line 363
    const-string v1, "OMX.broadcom.video_decoder.tunnel"

    .line 364
    .line 365
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-nez v1, :cond_f

    .line 370
    .line 371
    const-string v1, "OMX.broadcom.video_decoder.tunnel.secure"

    .line 372
    .line 373
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-nez v1, :cond_f

    .line 378
    .line 379
    const-string v1, "OMX.bcm.vdec.avc.tunnel"

    .line 380
    .line 381
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    if-nez v1, :cond_f

    .line 386
    .line 387
    const-string v1, "OMX.bcm.vdec.avc.tunnel.secure"

    .line 388
    .line 389
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    if-nez v1, :cond_f

    .line 394
    .line 395
    const-string v1, "OMX.bcm.vdec.hevc.tunnel"

    .line 396
    .line 397
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    if-nez v1, :cond_f

    .line 402
    .line 403
    const-string v1, "OMX.bcm.vdec.hevc.tunnel.secure"

    .line 404
    .line 405
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 406
    .line 407
    .line 408
    move-result v0

    .line 409
    if-nez v0, :cond_f

    .line 410
    .line 411
    :cond_d
    const-string v0, "Amazon"

    .line 412
    .line 413
    sget-object v1, Lr/w;->c:Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v0

    .line 419
    if-eqz v0, :cond_e

    .line 420
    .line 421
    const-string v0, "AFTS"

    .line 422
    .line 423
    sget-object v1, Lr/w;->d:Ljava/lang/String;

    .line 424
    .line 425
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    if-eqz v0, :cond_e

    .line 430
    .line 431
    iget-boolean p1, p1, LE/q;->f:Z

    .line 432
    .line 433
    if-eqz p1, :cond_e

    .line 434
    .line 435
    goto :goto_6

    .line 436
    :cond_e
    invoke-virtual {p0}, LE/v;->O()Z

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    if-eqz p1, :cond_10

    .line 441
    .line 442
    :cond_f
    :goto_6
    move v8, v9

    .line 443
    :cond_10
    iput-boolean v8, p0, LE/v;->h0:Z

    .line 444
    .line 445
    iget-object p1, p0, LE/v;->T:LE/n;

    .line 446
    .line 447
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 448
    .line 449
    .line 450
    iget p1, p0, Lv/f;->q:I

    .line 451
    .line 452
    if-ne p1, p2, :cond_11

    .line 453
    .line 454
    iget-object p1, p0, Lv/f;->p:Lr/q;

    .line 455
    .line 456
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 457
    .line 458
    .line 459
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 460
    .line 461
    .line 462
    move-result-wide p1

    .line 463
    const-wide/16 v0, 0x3e8

    .line 464
    .line 465
    add-long/2addr p1, v0

    .line 466
    iput-wide p1, p0, LE/v;->j0:J

    .line 467
    .line 468
    :cond_11
    iget-object p1, p0, LE/v;->G0:Lv/g;

    .line 469
    .line 470
    iget p2, p1, Lv/g;->a:I

    .line 471
    .line 472
    add-int/2addr p2, v9

    .line 473
    iput p2, p1, Lv/g;->a:I

    .line 474
    .line 475
    sub-long v5, v3, v5

    .line 476
    .line 477
    move-object v2, p0

    .line 478
    invoke-virtual/range {v2 .. v7}, LE/v;->Y(JJLjava/lang/String;)V

    .line 479
    .line 480
    .line 481
    return-void

    .line 482
    :catchall_0
    move-exception v0

    .line 483
    move-object p1, v0

    .line 484
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 485
    .line 486
    .line 487
    throw p1
.end method

.method public final U(JJ)Z
    .locals 2

    .line 1
    cmp-long v0, p3, p1

    .line 2
    .line 3
    if-gez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LE/v;->L:Lo/n;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lo/n;->n:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "audio/opus"

    .line 12
    .line 13
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sub-long/2addr p1, p3

    .line 20
    const-wide/32 p3, 0x13880

    .line 21
    .line 22
    .line 23
    cmp-long p1, p1, p3

    .line 24
    .line 25
    if-gtz p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method

.method public final V()V
    .locals 8

    .line 1
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 2
    .line 3
    if-nez v0, :cond_b

    .line 4
    .line 5
    iget-boolean v0, p0, LE/v;->p0:Z

    .line 6
    .line 7
    if-nez v0, :cond_b

    .line 8
    .line 9
    iget-object v0, p0, LE/v;->K:Lo/n;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_7

    .line 14
    .line 15
    :cond_0
    iget-object v1, v0, Lo/n;->n:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v2, p0, LE/v;->N:LA/c;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v0}, LE/v;->s0(Lo/n;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, LE/v;->G()V

    .line 29
    .line 30
    .line 31
    const-string v0, "audio/mp4a-latm"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v2, p0, LE/v;->G:LE/i;

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    const-string v0, "audio/mpeg"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_1

    .line 48
    .line 49
    const-string v0, "audio/opus"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    iput v3, v2, LE/i;->u:I

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    const/16 v0, 0x20

    .line 67
    .line 68
    iput v0, v2, LE/i;->u:I

    .line 69
    .line 70
    :goto_0
    iput-boolean v3, p0, LE/v;->p0:Z

    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    iget-object v2, p0, LE/v;->N:LA/c;

    .line 74
    .line 75
    invoke-virtual {p0, v2}, LE/v;->o0(LA/c;)V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 79
    .line 80
    const/4 v4, 0x4

    .line 81
    const/4 v5, 0x0

    .line 82
    if-eqz v2, :cond_7

    .line 83
    .line 84
    iget-object v2, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 85
    .line 86
    if-nez v2, :cond_3

    .line 87
    .line 88
    move v2, v3

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    move v2, v5

    .line 91
    :goto_1
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 95
    .line 96
    invoke-virtual {v2}, LA/c;->z()Lu/a;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-boolean v7, LA/k;->a:Z

    .line 101
    .line 102
    if-eqz v7, :cond_5

    .line 103
    .line 104
    instance-of v7, v6, LA/k;

    .line 105
    .line 106
    if-eqz v7, :cond_5

    .line 107
    .line 108
    invoke-virtual {v2}, LA/c;->D()I

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eq v7, v3, :cond_4

    .line 113
    .line 114
    if-eq v7, v4, :cond_5

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_4
    invoke-virtual {v2}, LA/c;->A()LA/d;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, LE/v;->K:Lo/n;

    .line 125
    .line 126
    iget v2, v0, LA/d;->j:I

    .line 127
    .line 128
    invoke-virtual {p0, v0, v1, v5, v2}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    throw v0

    .line 133
    :cond_5
    if-nez v6, :cond_6

    .line 134
    .line 135
    invoke-virtual {v2}, LA/c;->A()LA/d;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    if-eqz v2, :cond_a

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_6
    instance-of v2, v6, LA/k;

    .line 143
    .line 144
    if-eqz v2, :cond_7

    .line 145
    .line 146
    check-cast v6, LA/k;

    .line 147
    .line 148
    :try_start_0
    new-instance v2, Landroid/media/MediaCrypto;

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    const/4 v7, 0x0

    .line 152
    invoke-direct {v2, v6, v7}, Landroid/media/MediaCrypto;-><init>(Ljava/util/UUID;[B)V

    .line 153
    .line 154
    .line 155
    iput-object v2, p0, LE/v;->P:Landroid/media/MediaCrypto;
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :catch_0
    move-exception v0

    .line 159
    iget-object v1, p0, LE/v;->K:Lo/n;

    .line 160
    .line 161
    const/16 v2, 0x1776

    .line 162
    .line 163
    invoke-virtual {p0, v0, v1, v5, v2}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    throw v0

    .line 168
    :cond_7
    :goto_2
    :try_start_1
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 169
    .line 170
    if-eqz v2, :cond_9

    .line 171
    .line 172
    invoke-virtual {v2}, LA/c;->D()I

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    const/4 v6, 0x3

    .line 177
    if-eq v2, v6, :cond_8

    .line 178
    .line 179
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 180
    .line 181
    invoke-virtual {v2}, LA/c;->D()I

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-ne v2, v4, :cond_9

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :catch_1
    move-exception v1

    .line 189
    goto :goto_6

    .line 190
    :cond_8
    :goto_3
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 191
    .line 192
    invoke-static {v1}, Lr/k;->h(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v2, v1}, LA/c;->K(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_9

    .line 200
    .line 201
    goto :goto_4

    .line 202
    :cond_9
    move v3, v5

    .line 203
    :goto_4
    iget-object v1, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 204
    .line 205
    invoke-virtual {p0, v1, v3}, LE/v;->W(Landroid/media/MediaCrypto;Z)V
    :try_end_1
    .catch LE/t; {:try_start_1 .. :try_end_1} :catch_1

    .line 206
    .line 207
    .line 208
    :cond_a
    :goto_5
    iget-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 209
    .line 210
    if-eqz v0, :cond_b

    .line 211
    .line 212
    iget-object v1, p0, LE/v;->T:LE/n;

    .line 213
    .line 214
    if-nez v1, :cond_b

    .line 215
    .line 216
    invoke-virtual {v0}, Landroid/media/MediaCrypto;->release()V

    .line 217
    .line 218
    .line 219
    const/4 v0, 0x0

    .line 220
    iput-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 221
    .line 222
    return-void

    .line 223
    :goto_6
    const/16 v2, 0xfa1

    .line 224
    .line 225
    invoke-virtual {p0, v1, v0, v5, v2}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    throw v0

    .line 230
    :cond_b
    :goto_7
    return-void
.end method

.method public final W(Landroid/media/MediaCrypto;Z)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p2

    .line 4
    .line 5
    iget-object v9, v1, LE/v;->K:Lo/n;

    .line 6
    .line 7
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 11
    .line 12
    const/4 v10, 0x0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {v1, v6}, LE/v;->M(Z)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Ljava/util/ArrayDeque;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v2, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 25
    .line 26
    check-cast v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    iget-object v2, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, LE/q;

    .line 42
    .line 43
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :cond_0
    :goto_0
    iput-object v10, v1, LE/v;->Z:LE/t;
    :try_end_0
    .catch LE/z; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :goto_1
    new-instance v2, LE/t;

    .line 53
    .line 54
    const v3, -0xc34e

    .line 55
    .line 56
    .line 57
    invoke-direct {v2, v9, v0, v6, v3}, LE/t;-><init>(Lo/n;LE/z;ZI)V

    .line 58
    .line 59
    .line 60
    throw v2

    .line 61
    :cond_1
    :goto_2
    iget-object v0, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_7

    .line 68
    .line 69
    iget-object v11, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 70
    .line 71
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    :goto_3
    iget-object v0, v1, LE/v;->T:LE/n;

    .line 75
    .line 76
    if-nez v0, :cond_6

    .line 77
    .line 78
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->peekFirst()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    move-object v7, v0

    .line 83
    check-cast v7, LE/q;

    .line 84
    .line 85
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v7}, LE/v;->q0(LE/q;)Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-nez v0, :cond_2

    .line 93
    .line 94
    return-void

    .line 95
    :cond_2
    move-object/from16 v12, p1

    .line 96
    .line 97
    :try_start_1
    invoke-virtual {v1, v7, v12}, LE/v;->T(LE/q;Landroid/media/MediaCrypto;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 98
    .line 99
    .line 100
    goto :goto_3

    .line 101
    :catch_1
    move-exception v0

    .line 102
    move-object v4, v0

    .line 103
    new-instance v0, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    const-string v2, "Failed to initialize decoder: "

    .line 106
    .line 107
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    const-string v2, "MediaCodecRenderer"

    .line 118
    .line 119
    invoke-static {v2, v0, v4}, Lr/k;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    new-instance v2, LE/t;

    .line 126
    .line 127
    new-instance v0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v3, "Decoder init failed: "

    .line 130
    .line 131
    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget-object v3, v7, LE/q;->a:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v3, ", "

    .line 140
    .line 141
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    iget-object v5, v9, Lo/n;->n:Ljava/lang/String;

    .line 152
    .line 153
    instance-of v0, v4, Landroid/media/MediaCodec$CodecException;

    .line 154
    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    move-object v0, v4

    .line 158
    check-cast v0, Landroid/media/MediaCodec$CodecException;

    .line 159
    .line 160
    invoke-virtual {v0}, Landroid/media/MediaCodec$CodecException;->getDiagnosticInfo()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    move-object v8, v0

    .line 165
    goto :goto_4

    .line 166
    :cond_3
    move-object v8, v10

    .line 167
    :goto_4
    invoke-direct/range {v2 .. v8}, LE/t;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLE/q;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v1, v2}, LE/v;->X(Ljava/lang/Exception;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v1, LE/v;->Z:LE/t;

    .line 174
    .line 175
    if-nez v0, :cond_4

    .line 176
    .line 177
    iput-object v2, v1, LE/v;->Z:LE/t;

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_4
    new-instance v13, LE/t;

    .line 181
    .line 182
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v14

    .line 186
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    iget-object v2, v0, LE/t;->j:Ljava/lang/String;

    .line 191
    .line 192
    iget-boolean v3, v0, LE/t;->k:Z

    .line 193
    .line 194
    iget-object v4, v0, LE/t;->l:LE/q;

    .line 195
    .line 196
    iget-object v0, v0, LE/t;->m:Ljava/lang/String;

    .line 197
    .line 198
    move-object/from16 v19, v0

    .line 199
    .line 200
    move-object/from16 v16, v2

    .line 201
    .line 202
    move/from16 v17, v3

    .line 203
    .line 204
    move-object/from16 v18, v4

    .line 205
    .line 206
    invoke-direct/range {v13 .. v19}, LE/t;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLE/q;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iput-object v13, v1, LE/v;->Z:LE/t;

    .line 210
    .line 211
    :goto_5
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-nez v0, :cond_5

    .line 216
    .line 217
    goto/16 :goto_3

    .line 218
    .line 219
    :cond_5
    iget-object v0, v1, LE/v;->Z:LE/t;

    .line 220
    .line 221
    throw v0

    .line 222
    :cond_6
    iput-object v10, v1, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 223
    .line 224
    return-void

    .line 225
    :cond_7
    new-instance v0, LE/t;

    .line 226
    .line 227
    const v2, -0xc34f

    .line 228
    .line 229
    .line 230
    invoke-direct {v0, v9, v10, v6, v2}, LE/t;-><init>(Lo/n;LE/z;ZI)V

    .line 231
    .line 232
    .line 233
    throw v0
.end method

.method public abstract X(Ljava/lang/Exception;)V
.end method

.method public abstract Y(JJLjava/lang/String;)V
.end method

.method public abstract Z(Ljava/lang/String;)V
.end method

.method public a0(Ll1/n;)Lv/h;
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LE/v;->D0:Z

    .line 3
    .line 4
    iget-object v1, p1, Ll1/n;->k:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast v1, Lo/n;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v2, v1, Lo/n;->n:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz v2, :cond_24

    .line 15
    .line 16
    const-string v4, "video/av01"

    .line 17
    .line 18
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v2, v1, Lo/n;->q:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, Lo/n;->a()Lo/m;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v4, v1, Lo/m;->p:Ljava/util/List;

    .line 38
    .line 39
    new-instance v2, Lo/n;

    .line 40
    .line 41
    invoke-direct {v2, v1}, Lo/n;-><init>(Lo/m;)V

    .line 42
    .line 43
    .line 44
    move-object v8, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v8, v1

    .line 47
    :goto_0
    iget-object p1, p1, Ll1/n;->j:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, LA/c;

    .line 50
    .line 51
    iget-object v1, p0, LE/v;->N:LA/c;

    .line 52
    .line 53
    if-ne v1, p1, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1, v4}, LA/c;->p(LA/f;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v1, v4}, LA/c;->J(LA/f;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_1
    iput-object p1, p0, LE/v;->N:LA/c;

    .line 67
    .line 68
    iput-object v8, p0, LE/v;->K:Lo/n;

    .line 69
    .line 70
    iget-boolean p1, p0, LE/v;->p0:Z

    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    iput-boolean v0, p0, LE/v;->r0:Z

    .line 75
    .line 76
    return-object v4

    .line 77
    :cond_4
    iget-object p1, p0, LE/v;->T:LE/n;

    .line 78
    .line 79
    if-nez p1, :cond_5

    .line 80
    .line 81
    iput-object v4, p0, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 82
    .line 83
    invoke-virtual {p0}, LE/v;->V()V

    .line 84
    .line 85
    .line 86
    return-object v4

    .line 87
    :cond_5
    iget-object v1, p0, LE/v;->a0:LE/q;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    iget-object v7, p0, LE/v;->U:Lo/n;

    .line 93
    .line 94
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    iget-object v2, p0, LE/v;->M:LA/c;

    .line 98
    .line 99
    iget-object v4, p0, LE/v;->N:LA/c;

    .line 100
    .line 101
    const/16 v5, 0x17

    .line 102
    .line 103
    const/4 v6, 0x3

    .line 104
    const/4 v9, 0x2

    .line 105
    if-ne v2, v4, :cond_6

    .line 106
    .line 107
    goto/16 :goto_2

    .line 108
    .line 109
    :cond_6
    if-eqz v4, :cond_22

    .line 110
    .line 111
    if-nez v2, :cond_7

    .line 112
    .line 113
    goto/16 :goto_a

    .line 114
    .line 115
    :cond_7
    invoke-virtual {v4}, LA/c;->z()Lu/a;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    if-nez v10, :cond_8

    .line 120
    .line 121
    goto/16 :goto_a

    .line 122
    .line 123
    :cond_8
    invoke-virtual {v2}, LA/c;->z()Lu/a;

    .line 124
    .line 125
    .line 126
    move-result-object v11

    .line 127
    if-eqz v11, :cond_22

    .line 128
    .line 129
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    move-result-object v12

    .line 133
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    invoke-virtual {v12, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v11

    .line 141
    if-nez v11, :cond_9

    .line 142
    .line 143
    goto/16 :goto_a

    .line 144
    .line 145
    :cond_9
    instance-of v10, v10, LA/k;

    .line 146
    .line 147
    if-nez v10, :cond_a

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_a
    invoke-virtual {v4}, LA/c;->C()Ljava/util/UUID;

    .line 151
    .line 152
    .line 153
    move-result-object v10

    .line 154
    invoke-virtual {v2}, LA/c;->C()Ljava/util/UUID;

    .line 155
    .line 156
    .line 157
    move-result-object v11

    .line 158
    invoke-virtual {v10, v11}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v10

    .line 162
    if-nez v10, :cond_b

    .line 163
    .line 164
    goto/16 :goto_a

    .line 165
    .line 166
    :cond_b
    sget v10, Lr/w;->a:I

    .line 167
    .line 168
    if-ge v10, v5, :cond_c

    .line 169
    .line 170
    goto/16 :goto_a

    .line 171
    .line 172
    :cond_c
    sget-object v10, Lo/e;->e:Ljava/util/UUID;

    .line 173
    .line 174
    invoke-virtual {v2}, LA/c;->C()Ljava/util/UUID;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v10, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-nez v2, :cond_22

    .line 183
    .line 184
    invoke-virtual {v4}, LA/c;->C()Ljava/util/UUID;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v10, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_d

    .line 193
    .line 194
    goto/16 :goto_a

    .line 195
    .line 196
    :cond_d
    iget-boolean v2, v1, LE/q;->f:Z

    .line 197
    .line 198
    if-nez v2, :cond_f

    .line 199
    .line 200
    invoke-virtual {v4}, LA/c;->D()I

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-eq v2, v9, :cond_22

    .line 205
    .line 206
    invoke-virtual {v4}, LA/c;->D()I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eq v2, v6, :cond_e

    .line 211
    .line 212
    invoke-virtual {v4}, LA/c;->D()I

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    const/4 v10, 0x4

    .line 217
    if-ne v2, v10, :cond_f

    .line 218
    .line 219
    :cond_e
    iget-object v2, v8, Lo/n;->n:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v2}, LA/c;->K(Ljava/lang/String;)Z

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    if-eqz v2, :cond_f

    .line 229
    .line 230
    goto/16 :goto_a

    .line 231
    .line 232
    :cond_f
    :goto_2
    iget-object v2, p0, LE/v;->N:LA/c;

    .line 233
    .line 234
    iget-object v4, p0, LE/v;->M:LA/c;

    .line 235
    .line 236
    if-eq v2, v4, :cond_10

    .line 237
    .line 238
    move v2, v0

    .line 239
    goto :goto_3

    .line 240
    :cond_10
    move v2, v3

    .line 241
    :goto_3
    if-eqz v2, :cond_12

    .line 242
    .line 243
    sget v4, Lr/w;->a:I

    .line 244
    .line 245
    if-lt v4, v5, :cond_11

    .line 246
    .line 247
    goto :goto_4

    .line 248
    :cond_11
    move v4, v3

    .line 249
    goto :goto_5

    .line 250
    :cond_12
    :goto_4
    move v4, v0

    .line 251
    :goto_5
    invoke-static {v4}, Lr/k;->g(Z)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0, v1, v7, v8}, LE/v;->E(LE/q;Lo/n;Lo/n;)Lv/h;

    .line 255
    .line 256
    .line 257
    move-result-object v4

    .line 258
    iget v5, v4, Lv/h;->d:I

    .line 259
    .line 260
    if-eqz v5, :cond_1d

    .line 261
    .line 262
    const/16 v10, 0x10

    .line 263
    .line 264
    if-eq v5, v0, :cond_19

    .line 265
    .line 266
    if-eq v5, v9, :cond_15

    .line 267
    .line 268
    if-ne v5, v6, :cond_14

    .line 269
    .line 270
    invoke-virtual {p0, v8}, LE/v;->u0(Lo/n;)Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-nez v0, :cond_13

    .line 275
    .line 276
    goto/16 :goto_9

    .line 277
    .line 278
    :cond_13
    iput-object v8, p0, LE/v;->U:Lo/n;

    .line 279
    .line 280
    if-eqz v2, :cond_1f

    .line 281
    .line 282
    invoke-virtual {p0}, LE/v;->H()Z

    .line 283
    .line 284
    .line 285
    move-result v0

    .line 286
    if-nez v0, :cond_1f

    .line 287
    .line 288
    :goto_6
    move v10, v9

    .line 289
    goto/16 :goto_9

    .line 290
    .line 291
    :cond_14
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 292
    .line 293
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 294
    .line 295
    .line 296
    throw p1

    .line 297
    :cond_15
    invoke-virtual {p0, v8}, LE/v;->u0(Lo/n;)Z

    .line 298
    .line 299
    .line 300
    move-result v11

    .line 301
    if-nez v11, :cond_16

    .line 302
    .line 303
    goto :goto_9

    .line 304
    :cond_16
    iput-boolean v0, p0, LE/v;->s0:Z

    .line 305
    .line 306
    iput v0, p0, LE/v;->t0:I

    .line 307
    .line 308
    iget v10, p0, LE/v;->b0:I

    .line 309
    .line 310
    if-eq v10, v9, :cond_18

    .line 311
    .line 312
    if-ne v10, v0, :cond_17

    .line 313
    .line 314
    iget v10, v8, Lo/n;->u:I

    .line 315
    .line 316
    iget v11, v7, Lo/n;->u:I

    .line 317
    .line 318
    if-ne v10, v11, :cond_17

    .line 319
    .line 320
    iget v10, v8, Lo/n;->v:I

    .line 321
    .line 322
    iget v11, v7, Lo/n;->v:I

    .line 323
    .line 324
    if-ne v10, v11, :cond_17

    .line 325
    .line 326
    goto :goto_7

    .line 327
    :cond_17
    move v0, v3

    .line 328
    :cond_18
    :goto_7
    iput-boolean v0, p0, LE/v;->f0:Z

    .line 329
    .line 330
    iput-object v8, p0, LE/v;->U:Lo/n;

    .line 331
    .line 332
    if-eqz v2, :cond_1f

    .line 333
    .line 334
    invoke-virtual {p0}, LE/v;->H()Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    if-nez v0, :cond_1f

    .line 339
    .line 340
    goto :goto_6

    .line 341
    :cond_19
    invoke-virtual {p0, v8}, LE/v;->u0(Lo/n;)Z

    .line 342
    .line 343
    .line 344
    move-result v11

    .line 345
    if-nez v11, :cond_1a

    .line 346
    .line 347
    goto :goto_9

    .line 348
    :cond_1a
    iput-object v8, p0, LE/v;->U:Lo/n;

    .line 349
    .line 350
    if-eqz v2, :cond_1b

    .line 351
    .line 352
    invoke-virtual {p0}, LE/v;->H()Z

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    if-nez v0, :cond_1f

    .line 357
    .line 358
    goto :goto_6

    .line 359
    :cond_1b
    iget-boolean v2, p0, LE/v;->w0:Z

    .line 360
    .line 361
    if-eqz v2, :cond_1f

    .line 362
    .line 363
    iput v0, p0, LE/v;->u0:I

    .line 364
    .line 365
    iget-boolean v2, p0, LE/v;->d0:Z

    .line 366
    .line 367
    if-eqz v2, :cond_1c

    .line 368
    .line 369
    iput v6, p0, LE/v;->v0:I

    .line 370
    .line 371
    goto :goto_6

    .line 372
    :cond_1c
    iput v0, p0, LE/v;->v0:I

    .line 373
    .line 374
    goto :goto_8

    .line 375
    :cond_1d
    iget-boolean v2, p0, LE/v;->w0:Z

    .line 376
    .line 377
    if-eqz v2, :cond_1e

    .line 378
    .line 379
    iput v0, p0, LE/v;->u0:I

    .line 380
    .line 381
    iput v6, p0, LE/v;->v0:I

    .line 382
    .line 383
    goto :goto_8

    .line 384
    :cond_1e
    invoke-virtual {p0}, LE/v;->k0()V

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0}, LE/v;->V()V

    .line 388
    .line 389
    .line 390
    :cond_1f
    :goto_8
    move v10, v3

    .line 391
    :goto_9
    if-eqz v5, :cond_21

    .line 392
    .line 393
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 394
    .line 395
    if-ne v0, p1, :cond_20

    .line 396
    .line 397
    iget p1, p0, LE/v;->v0:I

    .line 398
    .line 399
    if-ne p1, v6, :cond_21

    .line 400
    .line 401
    :cond_20
    new-instance v5, Lv/h;

    .line 402
    .line 403
    iget-object v6, v1, LE/q;->a:Ljava/lang/String;

    .line 404
    .line 405
    const/4 v9, 0x0

    .line 406
    invoke-direct/range {v5 .. v10}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 407
    .line 408
    .line 409
    return-object v5

    .line 410
    :cond_21
    return-object v4

    .line 411
    :cond_22
    :goto_a
    iget-boolean p1, p0, LE/v;->w0:Z

    .line 412
    .line 413
    if-eqz p1, :cond_23

    .line 414
    .line 415
    iput v0, p0, LE/v;->u0:I

    .line 416
    .line 417
    iput v6, p0, LE/v;->v0:I

    .line 418
    .line 419
    goto :goto_b

    .line 420
    :cond_23
    invoke-virtual {p0}, LE/v;->k0()V

    .line 421
    .line 422
    .line 423
    invoke-virtual {p0}, LE/v;->V()V

    .line 424
    .line 425
    .line 426
    :goto_b
    new-instance v5, Lv/h;

    .line 427
    .line 428
    iget-object v6, v1, LE/q;->a:Ljava/lang/String;

    .line 429
    .line 430
    const/4 v9, 0x0

    .line 431
    const/16 v10, 0x80

    .line 432
    .line 433
    invoke-direct/range {v5 .. v10}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 434
    .line 435
    .line 436
    return-object v5

    .line 437
    :cond_24
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 438
    .line 439
    const-string v0, "Sample MIME type is null."

    .line 440
    .line 441
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 442
    .line 443
    .line 444
    const/16 v0, 0xfa5

    .line 445
    .line 446
    invoke-virtual {p0, p1, v1, v3, v0}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    throw p1
.end method

.method public abstract b0(Lo/n;Landroid/media/MediaFormat;)V
.end method

.method public c0()V
    .locals 0

    .line 1
    return-void
.end method

.method public d0(J)V
    .locals 3

    .line 1
    iput-wide p1, p0, LE/v;->I0:J

    .line 2
    .line 3
    :goto_0
    iget-object v0, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LE/u;

    .line 16
    .line 17
    iget-wide v1, v1, LE/u;->a:J

    .line 18
    .line 19
    cmp-long v1, p1, v1

    .line 20
    .line 21
    if-ltz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LE/u;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, LE/v;->p0(LE/u;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, LE/v;->e0()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-void
.end method

.method public abstract e0()V
.end method

.method public f0(Lu/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public g0(Lo/n;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final h0()V
    .locals 3

    .line 1
    iget v0, p0, LE/v;->v0:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    if-eq v0, v2, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    iput-boolean v1, p0, LE/v;->C0:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LE/v;->l0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p0}, LE/v;->k0()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LE/v;->V()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0}, LE/v;->K()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LE/v;->v0()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0}, LE/v;->K()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public abstract i0(JJLE/n;Ljava/nio/ByteBuffer;IIIJZZLo/n;)Z
.end method

.method public final j0(I)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lv/f;->l:Ll1/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ll1/n;->j()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LE/v;->D:Lu/f;

    .line 7
    .line 8
    invoke-virtual {v1}, Lu/f;->h()V

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    or-int/2addr p1, v2

    .line 13
    invoke-virtual {p0, v0, v1, p1}, Lv/f;->w(Ll1/n;Lu/f;I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/4 v3, -0x5

    .line 18
    const/4 v4, 0x1

    .line 19
    if-ne p1, v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, LE/v;->a0(Ll1/n;)Lv/h;

    .line 22
    .line 23
    .line 24
    return v4

    .line 25
    :cond_0
    const/4 v0, -0x4

    .line 26
    if-ne p1, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ls/d;->g(I)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iput-boolean v4, p0, LE/v;->B0:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LE/v;->h0()V

    .line 37
    .line 38
    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public final k0()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LE/v;->T:LE/n;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-interface {v1}, LE/n;->release()V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, LE/v;->G0:Lv/g;

    .line 10
    .line 11
    iget v2, v1, Lv/g;->b:I

    .line 12
    .line 13
    add-int/lit8 v2, v2, 0x1

    .line 14
    .line 15
    iput v2, v1, Lv/g;->b:I

    .line 16
    .line 17
    iget-object v1, p0, LE/v;->a0:LE/q;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    iget-object v1, v1, LE/q;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, LE/v;->Z(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_3

    .line 30
    :cond_0
    :goto_0
    iput-object v0, p0, LE/v;->T:LE/n;

    .line 31
    .line 32
    :try_start_1
    iget-object v1, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 33
    .line 34
    if-eqz v1, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/media/MediaCrypto;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_1
    move-exception v1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    :goto_1
    iput-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 43
    .line 44
    invoke-virtual {p0, v0}, LE/v;->o0(LA/c;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LE/v;->n0()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :goto_2
    iput-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 52
    .line 53
    invoke-virtual {p0, v0}, LE/v;->o0(LA/c;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LE/v;->n0()V

    .line 57
    .line 58
    .line 59
    throw v1

    .line 60
    :goto_3
    iput-object v0, p0, LE/v;->T:LE/n;

    .line 61
    .line 62
    :try_start_2
    iget-object v2, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 63
    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v2}, Landroid/media/MediaCrypto;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 67
    .line 68
    .line 69
    goto :goto_4

    .line 70
    :catchall_2
    move-exception v1

    .line 71
    goto :goto_5

    .line 72
    :cond_2
    :goto_4
    iput-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 73
    .line 74
    invoke-virtual {p0, v0}, LE/v;->o0(LA/c;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, LE/v;->n0()V

    .line 78
    .line 79
    .line 80
    throw v1

    .line 81
    :goto_5
    iput-object v0, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 82
    .line 83
    invoke-virtual {p0, v0}, LE/v;->o0(LA/c;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, LE/v;->n0()V

    .line 87
    .line 88
    .line 89
    throw v1
.end method

.method public l0()V
    .locals 0

    .line 1
    return-void
.end method

.method public m0()V
    .locals 3

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, LE/v;->k0:I

    .line 3
    .line 4
    iget-object v1, p0, LE/v;->E:Lu/f;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    iput-object v2, v1, Lu/f;->n:Ljava/nio/ByteBuffer;

    .line 8
    .line 9
    iput v0, p0, LE/v;->l0:I

    .line 10
    .line 11
    iput-object v2, p0, LE/v;->m0:Ljava/nio/ByteBuffer;

    .line 12
    .line 13
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    iput-wide v0, p0, LE/v;->j0:J

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-boolean v2, p0, LE/v;->x0:Z

    .line 22
    .line 23
    iput-wide v0, p0, LE/v;->i0:J

    .line 24
    .line 25
    iput-boolean v2, p0, LE/v;->w0:Z

    .line 26
    .line 27
    iput-boolean v2, p0, LE/v;->f0:Z

    .line 28
    .line 29
    iput-boolean v2, p0, LE/v;->g0:Z

    .line 30
    .line 31
    iput-boolean v2, p0, LE/v;->n0:Z

    .line 32
    .line 33
    iput-boolean v2, p0, LE/v;->o0:Z

    .line 34
    .line 35
    iput-wide v0, p0, LE/v;->z0:J

    .line 36
    .line 37
    iput-wide v0, p0, LE/v;->A0:J

    .line 38
    .line 39
    iput-wide v0, p0, LE/v;->I0:J

    .line 40
    .line 41
    iput v2, p0, LE/v;->u0:I

    .line 42
    .line 43
    iput v2, p0, LE/v;->v0:I

    .line 44
    .line 45
    iget-boolean v0, p0, LE/v;->s0:Z

    .line 46
    .line 47
    iput v0, p0, LE/v;->t0:I

    .line 48
    .line 49
    return-void
.end method

.method public n()Z
    .locals 7

    .line 1
    iget-object v0, p0, LE/v;->K:Lo/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-virtual {p0}, Lv/f;->k()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-boolean v0, p0, Lv/f;->w:Z

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lv/f;->r:LL/c0;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, LL/c0;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    :goto_0
    const/4 v2, 0x1

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget v0, p0, LE/v;->l0:I

    .line 28
    .line 29
    if-ltz v0, :cond_1

    .line 30
    .line 31
    move v0, v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v0, v1

    .line 34
    :goto_1
    if-nez v0, :cond_2

    .line 35
    .line 36
    iget-wide v3, p0, LE/v;->j0:J

    .line 37
    .line 38
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    cmp-long v0, v3, v5

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, Lv/f;->p:Lr/q;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    iget-wide v5, p0, LE/v;->j0:J

    .line 57
    .line 58
    cmp-long v0, v3, v5

    .line 59
    .line 60
    if-gez v0, :cond_3

    .line 61
    .line 62
    :cond_2
    return v2

    .line 63
    :cond_3
    return v1
.end method

.method public final n0()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LE/v;->m0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LE/v;->F0:Lv/m;

    .line 6
    .line 7
    iput-object v0, p0, LE/v;->Y:Ljava/util/ArrayDeque;

    .line 8
    .line 9
    iput-object v0, p0, LE/v;->a0:LE/q;

    .line 10
    .line 11
    iput-object v0, p0, LE/v;->U:Lo/n;

    .line 12
    .line 13
    iput-object v0, p0, LE/v;->V:Landroid/media/MediaFormat;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, LE/v;->W:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LE/v;->y0:Z

    .line 19
    .line 20
    const/high16 v1, -0x40800000    # -1.0f

    .line 21
    .line 22
    iput v1, p0, LE/v;->X:F

    .line 23
    .line 24
    iput v0, p0, LE/v;->b0:I

    .line 25
    .line 26
    iput-boolean v0, p0, LE/v;->c0:Z

    .line 27
    .line 28
    iput-boolean v0, p0, LE/v;->d0:Z

    .line 29
    .line 30
    iput-boolean v0, p0, LE/v;->e0:Z

    .line 31
    .line 32
    iput-boolean v0, p0, LE/v;->h0:Z

    .line 33
    .line 34
    iput-boolean v0, p0, LE/v;->s0:Z

    .line 35
    .line 36
    iput v0, p0, LE/v;->t0:I

    .line 37
    .line 38
    return-void
.end method

.method public o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LE/v;->K:Lo/n;

    .line 3
    .line 4
    sget-object v0, LE/u;->e:LE/u;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, LE/v;->p0(LE/u;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, LE/v;->L()Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final o0(LA/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE/v;->M:LA/c;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, v1}, LA/c;->p(LA/f;)V

    .line 10
    .line 11
    .line 12
    :cond_1
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LA/c;->J(LA/f;)V

    .line 15
    .line 16
    .line 17
    :cond_2
    :goto_0
    iput-object p1, p0, LE/v;->M:LA/c;

    .line 18
    .line 19
    return-void
.end method

.method public final p0(LE/u;)V
    .locals 4

    .line 1
    iput-object p1, p0, LE/v;->H0:LE/u;

    .line 2
    .line 3
    iget-wide v0, p1, LE/u;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, LE/v;->J0:Z

    .line 16
    .line 17
    invoke-virtual {p0}, LE/v;->c0()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public q(JZ)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LE/v;->B0:Z

    .line 3
    .line 4
    iput-boolean p1, p0, LE/v;->C0:Z

    .line 5
    .line 6
    iput-boolean p1, p0, LE/v;->E0:Z

    .line 7
    .line 8
    iget-boolean p2, p0, LE/v;->p0:Z

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, LE/v;->G:LE/i;

    .line 13
    .line 14
    invoke-virtual {p2}, LE/i;->h()V

    .line 15
    .line 16
    .line 17
    iget-object p2, p0, LE/v;->F:Lu/f;

    .line 18
    .line 19
    invoke-virtual {p2}, Lu/f;->h()V

    .line 20
    .line 21
    .line 22
    iput-boolean p1, p0, LE/v;->q0:Z

    .line 23
    .line 24
    iget-object p2, p0, LE/v;->J:Lx/z;

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    sget-object p3, Lp/d;->a:Ljava/nio/ByteBuffer;

    .line 30
    .line 31
    iput-object p3, p2, Lx/z;->a:Ljava/nio/ByteBuffer;

    .line 32
    .line 33
    iput p1, p2, Lx/z;->c:I

    .line 34
    .line 35
    const/4 p1, 0x2

    .line 36
    iput p1, p2, Lx/z;->b:I

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {p0}, LE/v;->L()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, LE/v;->V()V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    iget-object p1, p0, LE/v;->H0:LE/u;

    .line 49
    .line 50
    iget-object p1, p1, LE/u;->d:Ln0/d;

    .line 51
    .line 52
    invoke-virtual {p1}, Ln0/d;->g()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-lez p1, :cond_2

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, LE/v;->D0:Z

    .line 60
    .line 61
    :cond_2
    iget-object p1, p0, LE/v;->H0:LE/u;

    .line 62
    .line 63
    iget-object p1, p1, LE/u;->d:Ln0/d;

    .line 64
    .line 65
    invoke-virtual {p1}, Ln0/d;->b()V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public q0(LE/q;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public r0(Lu/f;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public s0(Lo/n;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public abstract t0(LE/k;Lo/n;)I
.end method

.method public final u0(Lo/n;)Z
    .locals 5

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 10
    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    iget v0, p0, LE/v;->v0:I

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_6

    .line 17
    .line 18
    iget v0, p0, Lv/f;->q:I

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget v0, p0, LE/v;->S:F

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lv/f;->s:[Lo/n;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, LE/v;->P(F[Lo/n;)F

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget v0, p0, LE/v;->X:F

    .line 38
    .line 39
    cmpl-float v3, v0, p1

    .line 40
    .line 41
    if-nez v3, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/high16 v3, -0x40800000    # -1.0f

    .line 45
    .line 46
    cmpl-float v4, p1, v3

    .line 47
    .line 48
    if-nez v4, :cond_4

    .line 49
    .line 50
    iget-boolean p1, p0, LE/v;->w0:Z

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    iput v2, p0, LE/v;->u0:I

    .line 55
    .line 56
    iput v1, p0, LE/v;->v0:I

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-virtual {p0}, LE/v;->k0()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, LE/v;->V()V

    .line 63
    .line 64
    .line 65
    :goto_0
    const/4 p1, 0x0

    .line 66
    return p1

    .line 67
    :cond_4
    cmpl-float v0, v0, v3

    .line 68
    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    iget v0, p0, LE/v;->C:F

    .line 72
    .line 73
    cmpl-float v0, p1, v0

    .line 74
    .line 75
    if-lez v0, :cond_6

    .line 76
    .line 77
    :cond_5
    new-instance v0, Landroid/os/Bundle;

    .line 78
    .line 79
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v1, "operating-rate"

    .line 83
    .line 84
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, LE/v;->T:LE/n;

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-interface {v1, v0}, LE/n;->a(Landroid/os/Bundle;)V

    .line 93
    .line 94
    .line 95
    iput p1, p0, LE/v;->X:F

    .line 96
    .line 97
    :cond_6
    :goto_1
    return v2
.end method

.method public v([Lo/n;JJLL/C;)V
    .locals 12

    .line 1
    iget-object p1, p0, LE/v;->H0:LE/u;

    .line 2
    .line 3
    iget-wide v0, p1, LE/u;->c:J

    .line 4
    .line 5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long p1, v0, v2

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    new-instance v4, LE/u;

    .line 15
    .line 16
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    move-wide v7, p2

    .line 22
    move-wide/from16 v9, p4

    .line 23
    .line 24
    invoke-direct/range {v4 .. v10}, LE/u;-><init>(JJJ)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v4}, LE/v;->p0(LE/u;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object p1, p0, LE/v;->I:Ljava/util/ArrayDeque;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-wide v0, p0, LE/v;->z0:J

    .line 40
    .line 41
    cmp-long v4, v0, v2

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    iget-wide v4, p0, LE/v;->I0:J

    .line 46
    .line 47
    cmp-long v6, v4, v2

    .line 48
    .line 49
    if-eqz v6, :cond_3

    .line 50
    .line 51
    cmp-long v0, v4, v0

    .line 52
    .line 53
    if-ltz v0, :cond_3

    .line 54
    .line 55
    :cond_1
    new-instance v5, LE/u;

    .line 56
    .line 57
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    move-wide v8, p2

    .line 63
    move-wide/from16 v10, p4

    .line 64
    .line 65
    invoke-direct/range {v5 .. v11}, LE/u;-><init>(JJJ)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v5}, LE/v;->p0(LE/u;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, LE/v;->H0:LE/u;

    .line 72
    .line 73
    iget-wide p1, p1, LE/u;->c:J

    .line 74
    .line 75
    cmp-long p1, p1, v2

    .line 76
    .line 77
    if-eqz p1, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0}, LE/v;->e0()V

    .line 80
    .line 81
    .line 82
    :cond_2
    return-void

    .line 83
    :cond_3
    new-instance v5, LE/u;

    .line 84
    .line 85
    iget-wide v6, p0, LE/v;->z0:J

    .line 86
    .line 87
    move-wide v8, p2

    .line 88
    move-wide/from16 v10, p4

    .line 89
    .line 90
    invoke-direct/range {v5 .. v11}, LE/u;-><init>(JJJ)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final v0()V
    .locals 4

    .line 1
    iget-object v0, p0, LE/v;->N:LA/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LA/c;->z()Lu/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, LA/k;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    iget-object v1, p0, LE/v;->P:Landroid/media/MediaCrypto;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    check-cast v0, LA/k;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {v1, v0}, Landroid/media/MediaCrypto;->setMediaDrmSession([B)V
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    iget-object v1, p0, LE/v;->K:Lo/n;

    .line 32
    .line 33
    const/16 v3, 0x1776

    .line 34
    .line 35
    invoke-virtual {p0, v0, v1, v2, v3}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    throw v0

    .line 40
    :cond_0
    :goto_0
    iget-object v0, p0, LE/v;->N:LA/c;

    .line 41
    .line 42
    invoke-virtual {p0, v0}, LE/v;->o0(LA/c;)V

    .line 43
    .line 44
    .line 45
    iput v2, p0, LE/v;->u0:I

    .line 46
    .line 47
    iput v2, p0, LE/v;->v0:I

    .line 48
    .line 49
    return-void
.end method

.method public final w0(J)V
    .locals 1

    .line 1
    iget-object v0, p0, LE/v;->H0:LE/u;

    .line 2
    .line 3
    iget-object v0, v0, LE/u;->d:Ln0/d;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Ln0/d;->e(J)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo/n;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-boolean p2, p0, LE/v;->J0:Z

    .line 14
    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LE/v;->V:Landroid/media/MediaFormat;

    .line 18
    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LE/v;->H0:LE/u;

    .line 22
    .line 23
    iget-object p1, p1, LE/u;->d:Ln0/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Ln0/d;->d()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Lo/n;

    .line 30
    .line 31
    :cond_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iput-object p1, p0, LE/v;->L:Lo/n;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-boolean p1, p0, LE/v;->W:Z

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object p1, p0, LE/v;->L:Lo/n;

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, LE/v;->L:Lo/n;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    iget-object p2, p0, LE/v;->V:Landroid/media/MediaFormat;

    .line 50
    .line 51
    invoke-virtual {p0, p1, p2}, LE/v;->b0(Lo/n;Landroid/media/MediaFormat;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p0, LE/v;->W:Z

    .line 56
    .line 57
    iput-boolean p1, p0, LE/v;->J0:Z

    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public x(JJ)V
    .locals 11

    .line 1
    iget-boolean v0, p0, LE/v;->E0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LE/v;->E0:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LE/v;->h0()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LE/v;->F0:Lv/m;

    .line 12
    .line 13
    if-nez v0, :cond_11

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    :try_start_0
    iget-boolean v2, p0, LE/v;->C0:Z

    .line 17
    .line 18
    if-eqz v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, LE/v;->l0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :catch_1
    move-exception p1

    .line 28
    goto/16 :goto_b

    .line 29
    .line 30
    :cond_1
    iget-object v2, p0, LE/v;->K:Lo/n;

    .line 31
    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    const/4 v2, 0x2

    .line 35
    invoke-virtual {p0, v2}, LE/v;->j0(I)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-virtual {p0}, LE/v;->V()V

    .line 43
    .line 44
    .line 45
    iget-boolean v2, p0, LE/v;->p0:Z

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    const-string v2, "bypassRender"

    .line 50
    .line 51
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, LE/v;->D(JJ)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_4
    iget-object v2, p0, LE/v;->T:LE/n;

    .line 67
    .line 68
    if-eqz v2, :cond_b

    .line 69
    .line 70
    iget-object v2, p0, Lv/f;->p:Lr/q;

    .line 71
    .line 72
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    .line 74
    .line 75
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 76
    .line 77
    .line 78
    move-result-wide v2

    .line 79
    const-string v4, "drainAndFeed"

    .line 80
    .line 81
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    invoke-virtual {p0, p1, p2, p3, p4}, LE/v;->I(JJ)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    if-eqz v4, :cond_7

    .line 94
    .line 95
    iget-wide v7, p0, LE/v;->Q:J

    .line 96
    .line 97
    cmp-long v4, v7, v5

    .line 98
    .line 99
    if-eqz v4, :cond_6

    .line 100
    .line 101
    iget-object v4, p0, Lv/f;->p:Lr/q;

    .line 102
    .line 103
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 107
    .line 108
    .line 109
    move-result-wide v9

    .line 110
    sub-long/2addr v9, v2

    .line 111
    cmp-long v4, v9, v7

    .line 112
    .line 113
    if-gez v4, :cond_5

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    move v4, v1

    .line 117
    goto :goto_3

    .line 118
    :cond_6
    :goto_2
    move v4, v0

    .line 119
    :goto_3
    if-eqz v4, :cond_7

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_7
    :goto_4
    invoke-virtual {p0}, LE/v;->J()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_a

    .line 127
    .line 128
    iget-wide p1, p0, LE/v;->Q:J

    .line 129
    .line 130
    cmp-long p3, p1, v5

    .line 131
    .line 132
    if-eqz p3, :cond_9

    .line 133
    .line 134
    iget-object p3, p0, Lv/f;->p:Lr/q;

    .line 135
    .line 136
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 140
    .line 141
    .line 142
    move-result-wide p3

    .line 143
    sub-long/2addr p3, v2

    .line 144
    cmp-long p1, p3, p1

    .line 145
    .line 146
    if-gez p1, :cond_8

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_8
    move p1, v1

    .line 150
    goto :goto_6

    .line 151
    :cond_9
    :goto_5
    move p1, v0

    .line 152
    :goto_6
    if-eqz p1, :cond_a

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 156
    .line 157
    .line 158
    goto :goto_7

    .line 159
    :cond_b
    iget-object p3, p0, LE/v;->G0:Lv/g;

    .line 160
    .line 161
    iget p4, p3, Lv/g;->d:I

    .line 162
    .line 163
    iget-object v2, p0, Lv/f;->r:LL/c0;

    .line 164
    .line 165
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    iget-wide v3, p0, Lv/f;->t:J

    .line 169
    .line 170
    sub-long/2addr p1, v3

    .line 171
    invoke-interface {v2, p1, p2}, LL/c0;->s(J)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    add-int/2addr p4, p1

    .line 176
    iput p4, p3, Lv/g;->d:I

    .line 177
    .line 178
    invoke-virtual {p0, v0}, LE/v;->j0(I)Z

    .line 179
    .line 180
    .line 181
    :goto_7
    iget-object p1, p0, LE/v;->G0:Lv/g;

    .line 182
    .line 183
    monitor-enter p1

    .line 184
    monitor-exit p1
    :try_end_0
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 185
    return-void

    .line 186
    :goto_8
    instance-of p2, p1, Landroid/media/MediaCodec$CodecException;

    .line 187
    .line 188
    if-eqz p2, :cond_c

    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    array-length p4, p3

    .line 196
    if-lez p4, :cond_10

    .line 197
    .line 198
    aget-object p3, p3, v1

    .line 199
    .line 200
    invoke-virtual {p3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p3

    .line 204
    const-string p4, "android.media.MediaCodec"

    .line 205
    .line 206
    invoke-virtual {p3, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result p3

    .line 210
    if-eqz p3, :cond_10

    .line 211
    .line 212
    :goto_9
    invoke-virtual {p0, p1}, LE/v;->X(Ljava/lang/Exception;)V

    .line 213
    .line 214
    .line 215
    if-eqz p2, :cond_d

    .line 216
    .line 217
    move-object p2, p1

    .line 218
    check-cast p2, Landroid/media/MediaCodec$CodecException;

    .line 219
    .line 220
    invoke-virtual {p2}, Landroid/media/MediaCodec$CodecException;->isRecoverable()Z

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    if-eqz p2, :cond_d

    .line 225
    .line 226
    move v1, v0

    .line 227
    :cond_d
    if-eqz v1, :cond_e

    .line 228
    .line 229
    invoke-virtual {p0}, LE/v;->k0()V

    .line 230
    .line 231
    .line 232
    :cond_e
    iget-object p2, p0, LE/v;->a0:LE/q;

    .line 233
    .line 234
    invoke-virtual {p0, p1, p2}, LE/v;->F(Ljava/lang/IllegalStateException;LE/q;)LE/p;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    iget p2, p1, LE/p;->j:I

    .line 239
    .line 240
    const/16 p3, 0x44d

    .line 241
    .line 242
    if-ne p2, p3, :cond_f

    .line 243
    .line 244
    const/16 p2, 0xfa6

    .line 245
    .line 246
    goto :goto_a

    .line 247
    :cond_f
    const/16 p2, 0xfa3

    .line 248
    .line 249
    :goto_a
    iget-object p3, p0, LE/v;->K:Lo/n;

    .line 250
    .line 251
    invoke-virtual {p0, p1, p3, v1, p2}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    throw p1

    .line 256
    :cond_10
    throw p1

    .line 257
    :goto_b
    iget-object p2, p0, LE/v;->K:Lo/n;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 260
    .line 261
    .line 262
    move-result p3

    .line 263
    invoke-static {p3}, Lr/w;->u(I)I

    .line 264
    .line 265
    .line 266
    move-result p3

    .line 267
    invoke-virtual {p0, p1, p2, v1, p3}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    throw p1

    .line 272
    :cond_11
    const/4 p1, 0x0

    .line 273
    iput-object p1, p0, LE/v;->F0:Lv/m;

    .line 274
    .line 275
    throw v0
.end method
