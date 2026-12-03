.class public final Lx/y;
.super LE/v;
.source "SourceFile"

# interfaces
.implements Lv/N;


# instance fields
.field public final L0:Landroid/content/Context;

.field public final M0:LR/y;

.field public final N0:Lx/v;

.field public final O0:LC/p;

.field public P0:I

.field public Q0:Z

.field public R0:Z

.field public S0:Lo/n;

.field public T0:Lo/n;

.field public U0:J

.field public V0:Z

.field public W0:Z

.field public X0:Z

.field public Y0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LE/m;Landroid/os/Handler;Lv/A;Lx/v;)V
    .locals 3

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LC/p;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, v1}, LC/p;-><init>(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const/4 v1, 0x1

    .line 16
    const v2, 0x472c4400    # 44100.0f

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, v1, p2, v2}, LE/v;-><init>(ILE/m;F)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Lx/y;->L0:Landroid/content/Context;

    .line 27
    .line 28
    iput-object p5, p0, Lx/y;->N0:Lx/v;

    .line 29
    .line 30
    iput-object v0, p0, Lx/y;->O0:LC/p;

    .line 31
    .line 32
    const/16 p1, -0x3e8

    .line 33
    .line 34
    iput p1, p0, Lx/y;->Y0:I

    .line 35
    .line 36
    new-instance p1, LR/y;

    .line 37
    .line 38
    invoke-direct {p1, p3, p4}, LR/y;-><init>(Landroid/os/Handler;Lv/A;)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lx/y;->M0:LR/y;

    .line 42
    .line 43
    new-instance p1, Lx/x;

    .line 44
    .line 45
    invoke-direct {p1, p0}, Lx/x;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p5, Lx/v;->r:Lx/x;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final E(LE/q;Lo/n;Lo/n;)Lv/h;
    .locals 8

    .line 1
    invoke-virtual {p1, p2, p3}, LE/q;->b(Lo/n;Lo/n;)Lv/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, v0, Lv/h;->e:I

    .line 6
    .line 7
    iget-object v2, p0, LE/v;->N:LA/c;

    .line 8
    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lx/y;->s0(Lo/n;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    const v2, 0x8000

    .line 18
    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    :cond_0
    invoke-virtual {p0, p1, p3}, Lx/y;->y0(LE/q;Lo/n;)I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    iget v3, p0, Lx/y;->P0:I

    .line 26
    .line 27
    if-le v2, v3, :cond_1

    .line 28
    .line 29
    or-int/lit8 v1, v1, 0x40

    .line 30
    .line 31
    :cond_1
    move v7, v1

    .line 32
    new-instance v2, Lv/h;

    .line 33
    .line 34
    iget-object v3, p1, LE/q;->a:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz v7, :cond_2

    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    :goto_0
    move v6, p1

    .line 40
    move-object v4, p2

    .line 41
    move-object v5, p3

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    iget p1, v0, Lv/h;->d:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :goto_1
    invoke-direct/range {v2 .. v7}, Lv/h;-><init>(Ljava/lang/String;Lo/n;Lo/n;II)V

    .line 47
    .line 48
    .line 49
    return-object v2
.end method

.method public final P(F[Lo/n;)F
    .locals 5

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, -0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    move v3, v1

    .line 5
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    .line 7
    aget-object v4, p2, v2

    .line 8
    .line 9
    iget v4, v4, Lo/n;->D:I

    .line 10
    .line 11
    if-eq v4, v1, :cond_0

    .line 12
    .line 13
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ne v3, v1, :cond_2

    .line 21
    .line 22
    const/high16 p1, -0x40800000    # -1.0f

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    int-to-float p2, v3

    .line 26
    mul-float/2addr p2, p1

    .line 27
    return p2
.end method

.method public final Q(LE/k;Lo/n;Z)Ljava/util/ArrayList;
    .locals 3

    .line 1
    iget-object v0, p2, Lo/n;->n:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    sget-object p1, LS0/Z;->n:LS0/Z;

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_0
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 10
    .line 11
    invoke-virtual {v0, p2}, Lx/v;->i(Lo/n;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const-string v0, "audio/raw"

    .line 18
    .line 19
    invoke-static {v0, v1, v1}, LE/D;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, LE/q;

    .line 36
    .line 37
    :goto_0
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-static {v0}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p1, p2, p3, v1}, LE/D;->g(LE/k;Lo/n;ZZ)LS0/Z;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    sget-object p3, LE/D;->a:Ljava/util/HashMap;

    .line 49
    .line 50
    new-instance p3, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LE/w;

    .line 56
    .line 57
    invoke-direct {p1, p2, v1}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    new-instance p2, LE/x;

    .line 61
    .line 62
    invoke-direct {p2, p1}, LE/x;-><init>(LE/C;)V

    .line 63
    .line 64
    .line 65
    invoke-static {p3, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 66
    .line 67
    .line 68
    return-object p3
.end method

.method public final R(LE/q;Lo/n;Landroid/media/MediaCrypto;F)LE/l;
    .locals 12

    .line 1
    move/from16 v0, p4

    .line 2
    .line 3
    iget-object v2, p0, Lv/f;->s:[Lo/n;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p0 .. p2}, Lx/y;->y0(LE/q;Lo/n;)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    iget-object v5, p1, LE/q;->a:Ljava/lang/String;

    .line 13
    .line 14
    array-length v6, v2

    .line 15
    const/4 v7, 0x0

    .line 16
    const/4 v8, 0x1

    .line 17
    if-ne v6, v8, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    array-length v6, v2

    .line 21
    move v9, v7

    .line 22
    :goto_0
    if-ge v9, v6, :cond_2

    .line 23
    .line 24
    aget-object v10, v2, v9

    .line 25
    .line 26
    invoke-virtual {p1, p2, v10}, LE/q;->b(Lo/n;Lo/n;)Lv/h;

    .line 27
    .line 28
    .line 29
    move-result-object v11

    .line 30
    iget v11, v11, Lv/h;->d:I

    .line 31
    .line 32
    if-eqz v11, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, p1, v10}, Lx/y;->y0(LE/q;Lo/n;)I

    .line 35
    .line 36
    .line 37
    move-result v10

    .line 38
    invoke-static {v4, v10}, Ljava/lang/Math;->max(II)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    :cond_1
    add-int/lit8 v9, v9, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    :goto_1
    iput v4, p0, Lx/y;->P0:I

    .line 46
    .line 47
    sget v2, Lr/w;->a:I

    .line 48
    .line 49
    const/16 v4, 0x18

    .line 50
    .line 51
    if-ge v2, v4, :cond_4

    .line 52
    .line 53
    const-string v6, "OMX.SEC.aac.dec"

    .line 54
    .line 55
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_4

    .line 60
    .line 61
    const-string v6, "samsung"

    .line 62
    .line 63
    sget-object v9, Lr/w;->c:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_4

    .line 70
    .line 71
    sget-object v6, Lr/w;->b:Ljava/lang/String;

    .line 72
    .line 73
    const-string v9, "zeroflte"

    .line 74
    .line 75
    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-nez v9, :cond_3

    .line 80
    .line 81
    const-string v9, "herolte"

    .line 82
    .line 83
    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    if-nez v9, :cond_3

    .line 88
    .line 89
    const-string v9, "heroqlte"

    .line 90
    .line 91
    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-eqz v6, :cond_4

    .line 96
    .line 97
    :cond_3
    move v6, v8

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    move v6, v7

    .line 100
    :goto_2
    iput-boolean v6, p0, Lx/y;->Q0:Z

    .line 101
    .line 102
    const-string v6, "OMX.google.opus.decoder"

    .line 103
    .line 104
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-nez v6, :cond_6

    .line 109
    .line 110
    const-string v6, "c2.android.opus.decoder"

    .line 111
    .line 112
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    if-nez v6, :cond_6

    .line 117
    .line 118
    const-string v6, "OMX.google.vorbis.decoder"

    .line 119
    .line 120
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    if-nez v6, :cond_6

    .line 125
    .line 126
    const-string v6, "c2.android.vorbis.decoder"

    .line 127
    .line 128
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    if-eqz v5, :cond_5

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    move v5, v7

    .line 136
    goto :goto_4

    .line 137
    :cond_6
    :goto_3
    move v5, v8

    .line 138
    :goto_4
    iput-boolean v5, p0, Lx/y;->R0:Z

    .line 139
    .line 140
    iget-object v5, p1, LE/q;->c:Ljava/lang/String;

    .line 141
    .line 142
    iget v6, p0, Lx/y;->P0:I

    .line 143
    .line 144
    new-instance v9, Landroid/media/MediaFormat;

    .line 145
    .line 146
    invoke-direct {v9}, Landroid/media/MediaFormat;-><init>()V

    .line 147
    .line 148
    .line 149
    const-string v10, "mime"

    .line 150
    .line 151
    invoke-virtual {v9, v10, v5}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    iget v5, p2, Lo/n;->C:I

    .line 155
    .line 156
    iget-object v10, p2, Lo/n;->n:Ljava/lang/String;

    .line 157
    .line 158
    const-string v11, "channel-count"

    .line 159
    .line 160
    invoke-virtual {v9, v11, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 161
    .line 162
    .line 163
    iget v5, p2, Lo/n;->D:I

    .line 164
    .line 165
    const-string v11, "sample-rate"

    .line 166
    .line 167
    invoke-virtual {v9, v11, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 168
    .line 169
    .line 170
    iget-object v11, p2, Lo/n;->q:Ljava/util/List;

    .line 171
    .line 172
    invoke-static {v9, v11}, Lr/k;->v(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 173
    .line 174
    .line 175
    const-string v11, "max-input-size"

    .line 176
    .line 177
    invoke-static {v9, v11, v6}, Lr/k;->r(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 178
    .line 179
    .line 180
    const/16 v6, 0x17

    .line 181
    .line 182
    if-lt v2, v6, :cond_8

    .line 183
    .line 184
    const-string v11, "priority"

    .line 185
    .line 186
    invoke-virtual {v9, v11, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 187
    .line 188
    .line 189
    const/high16 v11, -0x40800000    # -1.0f

    .line 190
    .line 191
    cmpl-float v11, v0, v11

    .line 192
    .line 193
    if-eqz v11, :cond_8

    .line 194
    .line 195
    if-ne v2, v6, :cond_7

    .line 196
    .line 197
    sget-object v6, Lr/w;->d:Ljava/lang/String;

    .line 198
    .line 199
    const-string v11, "ZTE B2017G"

    .line 200
    .line 201
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v11

    .line 205
    if-nez v11, :cond_8

    .line 206
    .line 207
    const-string v11, "AXON 7 mini"

    .line 208
    .line 209
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v6

    .line 213
    if-eqz v6, :cond_7

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_7
    const-string v6, "operating-rate"

    .line 217
    .line 218
    invoke-virtual {v9, v6, v0}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 219
    .line 220
    .line 221
    :cond_8
    :goto_5
    const/16 v0, 0x1c

    .line 222
    .line 223
    if-gt v2, v0, :cond_9

    .line 224
    .line 225
    const-string v0, "audio/ac4"

    .line 226
    .line 227
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    if-eqz v0, :cond_9

    .line 232
    .line 233
    const-string v0, "ac4-is-sync"

    .line 234
    .line 235
    invoke-virtual {v9, v0, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 236
    .line 237
    .line 238
    :cond_9
    const-string v0, "audio/raw"

    .line 239
    .line 240
    if-lt v2, v4, :cond_a

    .line 241
    .line 242
    iget v4, p2, Lo/n;->C:I

    .line 243
    .line 244
    new-instance v6, Lo/m;

    .line 245
    .line 246
    invoke-direct {v6}, Lo/m;-><init>()V

    .line 247
    .line 248
    .line 249
    invoke-static {v0}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    iput-object v8, v6, Lo/m;->m:Ljava/lang/String;

    .line 254
    .line 255
    iput v4, v6, Lo/m;->B:I

    .line 256
    .line 257
    iput v5, v6, Lo/m;->C:I

    .line 258
    .line 259
    const/4 v4, 0x4

    .line 260
    iput v4, v6, Lo/m;->D:I

    .line 261
    .line 262
    new-instance v5, Lo/n;

    .line 263
    .line 264
    invoke-direct {v5, v6}, Lo/n;-><init>(Lo/m;)V

    .line 265
    .line 266
    .line 267
    iget-object v6, p0, Lx/y;->N0:Lx/v;

    .line 268
    .line 269
    invoke-virtual {v6, v5}, Lx/v;->i(Lo/n;)I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    const/4 v6, 0x2

    .line 274
    if-ne v5, v6, :cond_a

    .line 275
    .line 276
    const-string v5, "pcm-encoding"

    .line 277
    .line 278
    invoke-virtual {v9, v5, v4}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 279
    .line 280
    .line 281
    :cond_a
    const/16 v4, 0x20

    .line 282
    .line 283
    if-lt v2, v4, :cond_b

    .line 284
    .line 285
    const-string v4, "max-output-channel-count"

    .line 286
    .line 287
    const/16 v5, 0x63

    .line 288
    .line 289
    invoke-virtual {v9, v4, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 290
    .line 291
    .line 292
    :cond_b
    const/16 v4, 0x23

    .line 293
    .line 294
    if-lt v2, v4, :cond_c

    .line 295
    .line 296
    iget v2, p0, Lx/y;->Y0:I

    .line 297
    .line 298
    neg-int v2, v2

    .line 299
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 300
    .line 301
    .line 302
    move-result v2

    .line 303
    const-string v4, "importance"

    .line 304
    .line 305
    invoke-virtual {v9, v4, v2}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 306
    .line 307
    .line 308
    :cond_c
    iget-object v2, p1, LE/q;->b:Ljava/lang/String;

    .line 309
    .line 310
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    move-result v2

    .line 314
    if-eqz v2, :cond_d

    .line 315
    .line 316
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-nez v0, :cond_d

    .line 321
    .line 322
    move-object v0, p2

    .line 323
    goto :goto_6

    .line 324
    :cond_d
    const/4 v0, 0x0

    .line 325
    :goto_6
    iput-object v0, p0, Lx/y;->T0:Lo/n;

    .line 326
    .line 327
    new-instance v0, LE/l;

    .line 328
    .line 329
    const/4 v4, 0x0

    .line 330
    iget-object v6, p0, Lx/y;->O0:LC/p;

    .line 331
    .line 332
    move-object v1, p1

    .line 333
    move-object v3, p2

    .line 334
    move-object v5, p3

    .line 335
    move-object v2, v9

    .line 336
    invoke-direct/range {v0 .. v6}, LE/l;-><init>(LE/q;Landroid/media/MediaFormat;Lo/n;Landroid/view/Surface;Landroid/media/MediaCrypto;LC/p;)V

    .line 337
    .line 338
    .line 339
    return-object v0
.end method

.method public final S(Lu/f;)V
    .locals 4

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p1, Lu/f;->l:Lo/n;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lo/n;->n:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "audio/opus"

    .line 14
    .line 15
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, LE/v;->p0:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p1, Lu/f;->q:Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, Lu/f;->l:Lo/n;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    iget p1, p1, Lo/n;->F:I

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v2, 0x8

    .line 42
    .line 43
    if-ne v1, v2, :cond_0

    .line 44
    .line 45
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getLong()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    const-wide/32 v2, 0xbb80

    .line 56
    .line 57
    .line 58
    mul-long/2addr v0, v2

    .line 59
    const-wide/32 v2, 0x3b9aca00

    .line 60
    .line 61
    .line 62
    div-long/2addr v0, v2

    .line 63
    long-to-int v0, v0

    .line 64
    iget-object v1, p0, Lx/y;->N0:Lx/v;

    .line 65
    .line 66
    iget-object v2, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 67
    .line 68
    if-eqz v2, :cond_0

    .line 69
    .line 70
    invoke-static {v2}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_0

    .line 75
    .line 76
    iget-object v2, v1, Lx/v;->t:Lx/p;

    .line 77
    .line 78
    if-eqz v2, :cond_0

    .line 79
    .line 80
    iget-boolean v2, v2, Lx/p;->k:Z

    .line 81
    .line 82
    if-eqz v2, :cond_0

    .line 83
    .line 84
    iget-object v1, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 85
    .line 86
    invoke-static {v1, p1, v0}, Lio/flutter/plugin/platform/o;->l(Landroid/media/AudioTrack;II)V

    .line 87
    .line 88
    .line 89
    :cond_0
    return-void
.end method

.method public final X(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    const-string v1, "Audio codec error"

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lr/k;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lx/y;->M0:LR/y;

    .line 9
    .line 10
    iget-object v1, v0, LR/y;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v2, Lx/g;

    .line 15
    .line 16
    const/4 v3, 0x3

    .line 17
    invoke-direct {v2, v0, p1, v3}, Lx/g;-><init>(LR/y;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final Y(JJLjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lx/y;->M0:LR/y;

    .line 2
    .line 3
    iget-object v7, v1, LR/y;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v7, :cond_0

    .line 6
    .line 7
    new-instance v0, Lx/g;

    .line 8
    .line 9
    move-wide v3, p1

    .line 10
    move-wide v5, p3

    .line 11
    move-object v2, p5

    .line 12
    invoke-direct/range {v0 .. v6}, Lx/g;-><init>(LR/y;Ljava/lang/String;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final Z(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lx/y;->M0:LR/y;

    .line 2
    .line 3
    iget-object v1, v0, LR/y;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v2, Lx/g;

    .line 8
    .line 9
    const/4 v3, 0x7

    .line 10
    invoke-direct {v2, v0, p1, v3}, Lx/g;-><init>(LR/y;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final a()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lx/y;->X0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lx/y;->X0:Z

    .line 5
    .line 6
    return v0
.end method

.method public final a0(Ll1/n;)Lv/h;
    .locals 4

    .line 1
    iget-object v0, p1, Ll1/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lo/n;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lx/y;->S0:Lo/n;

    .line 9
    .line 10
    invoke-super {p0, p1}, LE/v;->a0(Ll1/n;)Lv/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Lx/y;->M0:LR/y;

    .line 15
    .line 16
    iget-object v2, v1, LR/y;->a:Landroid/os/Handler;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v3, Lx/g;

    .line 21
    .line 22
    invoke-direct {v3, v1, v0, p1}, Lx/g;-><init>(LR/y;Lo/n;Lv/h;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    return-object p1
.end method

.method public final b(ILjava/lang/Object;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lx/y;->N0:Lx/v;

    .line 3
    .line 4
    if-eq p1, v0, :cond_15

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-eq p1, v0, :cond_11

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    if-eq p1, v0, :cond_e

    .line 11
    .line 12
    const/16 v0, 0xc

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eq p1, v0, :cond_a

    .line 16
    .line 17
    const/16 v0, 0x10

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/16 v4, 0x23

    .line 21
    .line 22
    if-eq p1, v0, :cond_8

    .line 23
    .line 24
    const/16 v0, 0x9

    .line 25
    .line 26
    if-eq p1, v0, :cond_5

    .line 27
    .line 28
    const/16 v0, 0xa

    .line 29
    .line 30
    if-eq p1, v0, :cond_0

    .line 31
    .line 32
    const/16 v0, 0xb

    .line 33
    .line 34
    if-ne p1, v0, :cond_16

    .line 35
    .line 36
    check-cast p2, Lv/E;

    .line 37
    .line 38
    iput-object p2, p0, LE/v;->O:Lv/E;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    check-cast p2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    iget p2, v1, Lx/v;->X:I

    .line 51
    .line 52
    if-eq p2, p1, :cond_2

    .line 53
    .line 54
    iput p1, v1, Lx/v;->X:I

    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    const/4 v3, 0x1

    .line 59
    :cond_1
    iput-boolean v3, v1, Lx/v;->W:Z

    .line 60
    .line 61
    invoke-virtual {v1}, Lx/v;->g()V

    .line 62
    .line 63
    .line 64
    :cond_2
    sget p2, Lr/w;->a:I

    .line 65
    .line 66
    if-lt p2, v4, :cond_16

    .line 67
    .line 68
    iget-object p2, p0, Lx/y;->O0:LC/p;

    .line 69
    .line 70
    if-eqz p2, :cond_16

    .line 71
    .line 72
    iget-object v0, p2, LC/p;->l:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Landroid/media/LoudnessCodecController;

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-static {v0}, LE/a;->d(Landroid/media/LoudnessCodecController;)V

    .line 79
    .line 80
    .line 81
    iput-object v2, p2, LC/p;->l:Ljava/lang/Object;

    .line 82
    .line 83
    :cond_3
    new-instance v0, LE/j;

    .line 84
    .line 85
    invoke-direct {v0, p2}, LE/j;-><init>(LC/p;)V

    .line 86
    .line 87
    .line 88
    invoke-static {p1, v0}, LE/a;->b(ILE/j;)Landroid/media/LoudnessCodecController;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p1, p2, LC/p;->l:Ljava/lang/Object;

    .line 93
    .line 94
    iget-object p2, p2, LC/p;->j:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p2, Ljava/util/HashSet;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    :cond_4
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_16

    .line 107
    .line 108
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Landroid/media/MediaCodec;

    .line 113
    .line 114
    invoke-static {p1, v0}, LE/a;->h(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-nez v0, :cond_4

    .line 119
    .line 120
    invoke-interface {p2}, Ljava/util/Iterator;->remove()V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    check-cast p2, Ljava/lang/Boolean;

    .line 128
    .line 129
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    iput-boolean p1, v1, Lx/v;->D:Z

    .line 134
    .line 135
    invoke-virtual {v1}, Lx/v;->x()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_6

    .line 140
    .line 141
    sget-object p1, Lo/F;->d:Lo/F;

    .line 142
    .line 143
    :goto_1
    move-object v3, p1

    .line 144
    goto :goto_2

    .line 145
    :cond_6
    iget-object p1, v1, Lx/v;->C:Lo/F;

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :goto_2
    new-instance v2, Lx/q;

    .line 149
    .line 150
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    invoke-direct/range {v2 .. v7}, Lx/q;-><init>(Lo/F;JJ)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Lx/v;->o()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eqz p1, :cond_7

    .line 168
    .line 169
    iput-object v2, v1, Lx/v;->A:Lx/q;

    .line 170
    .line 171
    return-void

    .line 172
    :cond_7
    iput-object v2, v1, Lx/v;->B:Lx/q;

    .line 173
    .line 174
    return-void

    .line 175
    :cond_8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    check-cast p2, Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    iput p1, p0, Lx/y;->Y0:I

    .line 185
    .line 186
    iget-object p1, p0, LE/v;->T:LE/n;

    .line 187
    .line 188
    if-nez p1, :cond_9

    .line 189
    .line 190
    goto/16 :goto_5

    .line 191
    .line 192
    :cond_9
    sget p2, Lr/w;->a:I

    .line 193
    .line 194
    if-lt p2, v4, :cond_16

    .line 195
    .line 196
    new-instance p2, Landroid/os/Bundle;

    .line 197
    .line 198
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 199
    .line 200
    .line 201
    iget v0, p0, Lx/y;->Y0:I

    .line 202
    .line 203
    neg-int v0, v0

    .line 204
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    const-string v1, "importance"

    .line 209
    .line 210
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 211
    .line 212
    .line 213
    invoke-interface {p1, p2}, LE/n;->a(Landroid/os/Bundle;)V

    .line 214
    .line 215
    .line 216
    return-void

    .line 217
    :cond_a
    sget p1, Lr/w;->a:I

    .line 218
    .line 219
    const/16 v0, 0x17

    .line 220
    .line 221
    if-lt p1, v0, :cond_16

    .line 222
    .line 223
    check-cast p2, Landroid/media/AudioDeviceInfo;

    .line 224
    .line 225
    if-nez p2, :cond_b

    .line 226
    .line 227
    move-object p1, v2

    .line 228
    goto :goto_3

    .line 229
    :cond_b
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    new-instance p1, Le1/b;

    .line 233
    .line 234
    const/16 v0, 0x1c

    .line 235
    .line 236
    invoke-direct {p1, p2, v0}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 237
    .line 238
    .line 239
    :goto_3
    iput-object p1, v1, Lx/v;->Z:Le1/b;

    .line 240
    .line 241
    iget-object p1, v1, Lx/v;->x:Lx/e;

    .line 242
    .line 243
    if-eqz p1, :cond_c

    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lx/e;->b(Landroid/media/AudioDeviceInfo;)V

    .line 246
    .line 247
    .line 248
    :cond_c
    iget-object p1, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 249
    .line 250
    if-eqz p1, :cond_16

    .line 251
    .line 252
    iget-object p2, v1, Lx/v;->Z:Le1/b;

    .line 253
    .line 254
    if-nez p2, :cond_d

    .line 255
    .line 256
    goto :goto_4

    .line 257
    :cond_d
    iget-object p2, p2, Le1/b;->k:Ljava/lang/Object;

    .line 258
    .line 259
    move-object v2, p2

    .line 260
    check-cast v2, Landroid/media/AudioDeviceInfo;

    .line 261
    .line 262
    :goto_4
    invoke-virtual {p1, v2}, Landroid/media/AudioTrack;->setPreferredDevice(Landroid/media/AudioDeviceInfo;)Z

    .line 263
    .line 264
    .line 265
    return-void

    .line 266
    :cond_e
    check-cast p2, Lo/d;

    .line 267
    .line 268
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 269
    .line 270
    .line 271
    iget-object p1, v1, Lx/v;->Y:Lo/d;

    .line 272
    .line 273
    invoke-virtual {p1, p2}, Lo/d;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    if-eqz p1, :cond_f

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_f
    iget-object p1, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 281
    .line 282
    if-eqz p1, :cond_10

    .line 283
    .line 284
    iget-object p1, v1, Lx/v;->Y:Lo/d;

    .line 285
    .line 286
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 287
    .line 288
    .line 289
    :cond_10
    iput-object p2, v1, Lx/v;->Y:Lo/d;

    .line 290
    .line 291
    return-void

    .line 292
    :cond_11
    check-cast p2, Lo/c;

    .line 293
    .line 294
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 295
    .line 296
    .line 297
    iget-object p1, v1, Lx/v;->z:Lo/c;

    .line 298
    .line 299
    invoke-virtual {p1, p2}, Lo/c;->equals(Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    if-eqz p1, :cond_12

    .line 304
    .line 305
    goto :goto_5

    .line 306
    :cond_12
    iput-object p2, v1, Lx/v;->z:Lo/c;

    .line 307
    .line 308
    iget-boolean p1, v1, Lx/v;->a0:Z

    .line 309
    .line 310
    if-eqz p1, :cond_13

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_13
    iget-object p1, v1, Lx/v;->x:Lx/e;

    .line 314
    .line 315
    if-eqz p1, :cond_14

    .line 316
    .line 317
    iput-object p2, p1, Lx/e;->i:Lo/c;

    .line 318
    .line 319
    iget-object v0, p1, Lx/e;->a:Landroid/content/Context;

    .line 320
    .line 321
    iget-object v2, p1, Lx/e;->h:Le1/b;

    .line 322
    .line 323
    invoke-static {v0, p2, v2}, Lx/b;->c(Landroid/content/Context;Lo/c;Le1/b;)Lx/b;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    invoke-virtual {p1, p2}, Lx/e;->a(Lx/b;)V

    .line 328
    .line 329
    .line 330
    :cond_14
    invoke-virtual {v1}, Lx/v;->g()V

    .line 331
    .line 332
    .line 333
    return-void

    .line 334
    :cond_15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    check-cast p2, Ljava/lang/Float;

    .line 338
    .line 339
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 340
    .line 341
    .line 342
    move-result p1

    .line 343
    iget p2, v1, Lx/v;->O:F

    .line 344
    .line 345
    cmpl-float p2, p2, p1

    .line 346
    .line 347
    if-eqz p2, :cond_16

    .line 348
    .line 349
    iput p1, v1, Lx/v;->O:F

    .line 350
    .line 351
    invoke-virtual {v1}, Lx/v;->o()Z

    .line 352
    .line 353
    .line 354
    move-result p1

    .line 355
    if-eqz p1, :cond_16

    .line 356
    .line 357
    iget-object p1, v1, Lx/v;->v:Landroid/media/AudioTrack;

    .line 358
    .line 359
    iget p2, v1, Lx/v;->O:F

    .line 360
    .line 361
    invoke-virtual {p1, p2}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 362
    .line 363
    .line 364
    :cond_16
    :goto_5
    return-void
.end method

.method public final b0(Lo/n;Landroid/media/MediaFormat;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lx/y;->T0:Lo/n;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object p1, v0

    .line 9
    goto/16 :goto_2

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LE/v;->T:LE/n;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lo/n;->n:Ljava/lang/String;

    .line 21
    .line 22
    iget v4, p1, Lo/n;->C:I

    .line 23
    .line 24
    const-string v5, "audio/raw"

    .line 25
    .line 26
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v6, 0x2

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget v0, p1, Lo/n;->E:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    sget v0, Lr/w;->a:I

    .line 37
    .line 38
    const/16 v7, 0x18

    .line 39
    .line 40
    if-lt v0, v7, :cond_3

    .line 41
    .line 42
    const-string v0, "pcm-encoding"

    .line 43
    .line 44
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-eqz v7, :cond_3

    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const-string v0, "v-bits-per-sample"

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    if-eqz v7, :cond_4

    .line 62
    .line 63
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    invoke-static {v0}, Lr/w;->y(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    move v0, v6

    .line 73
    :goto_0
    new-instance v7, Lo/m;

    .line 74
    .line 75
    invoke-direct {v7}, Lo/m;-><init>()V

    .line 76
    .line 77
    .line 78
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    iput-object v5, v7, Lo/m;->m:Ljava/lang/String;

    .line 83
    .line 84
    iput v0, v7, Lo/m;->D:I

    .line 85
    .line 86
    iget v0, p1, Lo/n;->F:I

    .line 87
    .line 88
    iput v0, v7, Lo/m;->E:I

    .line 89
    .line 90
    iget v0, p1, Lo/n;->G:I

    .line 91
    .line 92
    iput v0, v7, Lo/m;->F:I

    .line 93
    .line 94
    iget-object v0, p1, Lo/n;->l:Lo/B;

    .line 95
    .line 96
    iput-object v0, v7, Lo/m;->k:Lo/B;

    .line 97
    .line 98
    iget-object v0, p1, Lo/n;->a:Ljava/lang/String;

    .line 99
    .line 100
    iput-object v0, v7, Lo/m;->a:Ljava/lang/String;

    .line 101
    .line 102
    iget-object v0, p1, Lo/n;->b:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v0, v7, Lo/m;->b:Ljava/lang/String;

    .line 105
    .line 106
    iget-object v0, p1, Lo/n;->c:LS0/I;

    .line 107
    .line 108
    invoke-static {v0}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, v7, Lo/m;->c:LS0/I;

    .line 113
    .line 114
    iget-object v0, p1, Lo/n;->d:Ljava/lang/String;

    .line 115
    .line 116
    iput-object v0, v7, Lo/m;->d:Ljava/lang/String;

    .line 117
    .line 118
    iget v0, p1, Lo/n;->e:I

    .line 119
    .line 120
    iput v0, v7, Lo/m;->e:I

    .line 121
    .line 122
    iget p1, p1, Lo/n;->f:I

    .line 123
    .line 124
    iput p1, v7, Lo/m;->f:I

    .line 125
    .line 126
    const-string p1, "channel-count"

    .line 127
    .line 128
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, v7, Lo/m;->B:I

    .line 133
    .line 134
    const-string p1, "sample-rate"

    .line 135
    .line 136
    invoke-virtual {p2, p1}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    iput p1, v7, Lo/m;->C:I

    .line 141
    .line 142
    new-instance p1, Lo/n;

    .line 143
    .line 144
    invoke-direct {p1, v7}, Lo/n;-><init>(Lo/m;)V

    .line 145
    .line 146
    .line 147
    iget-boolean p2, p0, Lx/y;->Q0:Z

    .line 148
    .line 149
    const/4 v0, 0x6

    .line 150
    iget v5, p1, Lo/n;->C:I

    .line 151
    .line 152
    if-eqz p2, :cond_5

    .line 153
    .line 154
    if-ne v5, v0, :cond_5

    .line 155
    .line 156
    if-ge v4, v0, :cond_5

    .line 157
    .line 158
    new-array v3, v4, [I

    .line 159
    .line 160
    move p2, v2

    .line 161
    :goto_1
    if-ge p2, v4, :cond_b

    .line 162
    .line 163
    aput p2, v3, p2

    .line 164
    .line 165
    add-int/lit8 p2, p2, 0x1

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_5
    iget-boolean p2, p0, Lx/y;->R0:Z

    .line 169
    .line 170
    if-eqz p2, :cond_b

    .line 171
    .line 172
    const/4 p2, 0x3

    .line 173
    if-eq v5, p2, :cond_a

    .line 174
    .line 175
    const/4 v4, 0x5

    .line 176
    if-eq v5, v4, :cond_9

    .line 177
    .line 178
    if-eq v5, v0, :cond_8

    .line 179
    .line 180
    const/4 p2, 0x7

    .line 181
    if-eq v5, p2, :cond_7

    .line 182
    .line 183
    const/16 p2, 0x8

    .line 184
    .line 185
    if-eq v5, p2, :cond_6

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_6
    new-array v3, p2, [I

    .line 189
    .line 190
    fill-array-data v3, :array_0

    .line 191
    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_7
    new-array v3, p2, [I

    .line 195
    .line 196
    fill-array-data v3, :array_1

    .line 197
    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_8
    new-array v3, v0, [I

    .line 201
    .line 202
    fill-array-data v3, :array_2

    .line 203
    .line 204
    .line 205
    goto :goto_2

    .line 206
    :cond_9
    const/4 v0, 0x4

    .line 207
    filled-new-array {v2, v6, v1, p2, v0}, [I

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    goto :goto_2

    .line 212
    :cond_a
    filled-new-array {v2, v6, v1}, [I

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    :cond_b
    :goto_2
    :try_start_0
    sget p2, Lr/w;->a:I
    :try_end_0
    .catch Lx/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 217
    .line 218
    const/16 v0, 0x1d

    .line 219
    .line 220
    iget-object v4, p0, Lx/y;->N0:Lx/v;

    .line 221
    .line 222
    if-lt p2, v0, :cond_f

    .line 223
    .line 224
    :try_start_1
    iget-boolean v5, p0, LE/v;->p0:Z

    .line 225
    .line 226
    if-eqz v5, :cond_d

    .line 227
    .line 228
    iget-object v5, p0, Lv/f;->m:Lv/g0;

    .line 229
    .line 230
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 231
    .line 232
    .line 233
    iget v5, v5, Lv/g0;->a:I

    .line 234
    .line 235
    if-eqz v5, :cond_d

    .line 236
    .line 237
    iget-object v5, p0, Lv/f;->m:Lv/g0;

    .line 238
    .line 239
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 240
    .line 241
    .line 242
    iget v5, v5, Lv/g0;->a:I

    .line 243
    .line 244
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    if-lt p2, v0, :cond_c

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_c
    move v1, v2

    .line 251
    :goto_3
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 252
    .line 253
    .line 254
    iput v5, v4, Lx/v;->j:I

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :catch_0
    move-exception p1

    .line 258
    goto :goto_6

    .line 259
    :cond_d
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 260
    .line 261
    .line 262
    if-lt p2, v0, :cond_e

    .line 263
    .line 264
    goto :goto_4

    .line 265
    :cond_e
    move v1, v2

    .line 266
    :goto_4
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 267
    .line 268
    .line 269
    iput v2, v4, Lx/v;->j:I

    .line 270
    .line 271
    :cond_f
    :goto_5
    invoke-virtual {v4, p1, v3}, Lx/v;->d(Lo/n;[I)V
    :try_end_1
    .catch Lx/i; {:try_start_1 .. :try_end_1} :catch_0

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :goto_6
    iget-object p2, p1, Lx/i;->j:Lo/n;

    .line 276
    .line 277
    const/16 v0, 0x1389

    .line 278
    .line 279
    invoke-virtual {p0, p1, p2, v2, v0}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    throw p1

    .line 284
    nop

    .line 285
    :array_0
    .array-data 4
        0x0
        0x2
        0x1
        0x7
        0x5
        0x6
        0x3
        0x4
    .end array-data

    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    :array_1
    .array-data 4
        0x0
        0x2
        0x1
        0x6
        0x5
        0x3
        0x4
    .end array-data

    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    :array_2
    .array-data 4
        0x0
        0x2
        0x1
        0x5
        0x3
        0x4
    .end array-data
.end method

.method public final c(Lo/F;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lo/F;

    .line 7
    .line 8
    iget v2, p1, Lo/F;->a:F

    .line 9
    .line 10
    const v3, 0x3dcccccd    # 0.1f

    .line 11
    .line 12
    .line 13
    const/high16 v4, 0x41000000    # 8.0f

    .line 14
    .line 15
    invoke-static {v2, v3, v4}, Lr/w;->h(FFF)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget v5, p1, Lo/F;->b:F

    .line 20
    .line 21
    invoke-static {v5, v3, v4}, Lr/w;->h(FFF)F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-direct {v1, v2, v3}, Lo/F;-><init>(FF)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Lx/v;->C:Lo/F;

    .line 29
    .line 30
    invoke-virtual {v0}, Lx/v;->x()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0}, Lx/v;->v()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance v2, Lx/q;

    .line 41
    .line 42
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    move-object v3, p1

    .line 53
    invoke-direct/range {v2 .. v7}, Lx/q;-><init>(Lo/F;JJ)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lx/v;->o()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    iput-object v2, v0, Lx/v;->A:Lx/q;

    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iput-object v2, v0, Lx/v;->B:Lx/q;

    .line 66
    .line 67
    return-void
.end method

.method public final c0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d()Lo/F;
    .locals 1

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    iget-object v0, v0, Lx/v;->C:Lo/F;

    .line 4
    .line 5
    return-object v0
.end method

.method public final e()J
    .locals 2

    .line 1
    iget v0, p0, Lv/f;->q:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lx/y;->z0()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-wide v0, p0, Lx/y;->U0:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final e0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lx/v;->L:Z

    .line 5
    .line 6
    return-void
.end method

.method public final i()Lv/N;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final i0(JJLE/n;Ljava/nio/ByteBuffer;IIIJZZLo/n;)Z
    .locals 0

    .line 1
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lx/y;->T0:Lo/n;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    and-int/lit8 p1, p8, 0x2

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-interface {p5, p7}, LE/n;->f(I)V

    .line 17
    .line 18
    .line 19
    return p2

    .line 20
    :cond_0
    iget-object p1, p0, Lx/y;->N0:Lx/v;

    .line 21
    .line 22
    if-eqz p12, :cond_2

    .line 23
    .line 24
    if-eqz p5, :cond_1

    .line 25
    .line 26
    invoke-interface {p5, p7}, LE/n;->f(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p3, p0, LE/v;->G0:Lv/g;

    .line 30
    .line 31
    iget p4, p3, Lv/g;->f:I

    .line 32
    .line 33
    add-int/2addr p4, p9

    .line 34
    iput p4, p3, Lv/g;->f:I

    .line 35
    .line 36
    iput-boolean p2, p1, Lx/v;->L:Z

    .line 37
    .line 38
    return p2

    .line 39
    :cond_2
    :try_start_0
    invoke-virtual {p1, p10, p11, p6, p9}, Lx/v;->l(JLjava/nio/ByteBuffer;I)Z

    .line 40
    .line 41
    .line 42
    move-result p1
    :try_end_0
    .catch Lx/j; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lx/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    if-eqz p5, :cond_3

    .line 46
    .line 47
    invoke-interface {p5, p7}, LE/n;->f(I)V

    .line 48
    .line 49
    .line 50
    :cond_3
    iget-object p1, p0, LE/v;->G0:Lv/g;

    .line 51
    .line 52
    iget p3, p1, Lv/g;->e:I

    .line 53
    .line 54
    add-int/2addr p3, p9

    .line 55
    iput p3, p1, Lv/g;->e:I

    .line 56
    .line 57
    return p2

    .line 58
    :cond_4
    const/4 p1, 0x0

    .line 59
    return p1

    .line 60
    :catch_0
    move-exception p1

    .line 61
    iget-boolean p2, p0, LE/v;->p0:Z

    .line 62
    .line 63
    if-eqz p2, :cond_5

    .line 64
    .line 65
    iget-object p2, p0, Lv/f;->m:Lv/g0;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget p2, p2, Lv/g0;->a:I

    .line 71
    .line 72
    if-eqz p2, :cond_5

    .line 73
    .line 74
    const/16 p2, 0x138b

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    const/16 p2, 0x138a

    .line 78
    .line 79
    :goto_0
    iget-boolean p3, p1, Lx/k;->k:Z

    .line 80
    .line 81
    invoke-virtual {p0, p1, p14, p3, p2}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    throw p1

    .line 86
    :catch_1
    move-exception p1

    .line 87
    iget-object p2, p0, Lx/y;->S0:Lo/n;

    .line 88
    .line 89
    iget-boolean p3, p0, LE/v;->p0:Z

    .line 90
    .line 91
    if-eqz p3, :cond_6

    .line 92
    .line 93
    iget-object p3, p0, Lv/f;->m:Lv/g0;

    .line 94
    .line 95
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    iget p3, p3, Lv/g0;->a:I

    .line 99
    .line 100
    if-eqz p3, :cond_6

    .line 101
    .line 102
    const/16 p3, 0x138c

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    const/16 p3, 0x1389

    .line 106
    .line 107
    :goto_1
    iget-boolean p4, p1, Lx/j;->k:Z

    .line 108
    .line 109
    invoke-virtual {p0, p1, p2, p4, p3}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    throw p1
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    .line 2
    .line 3
    return-object v0
.end method

.method public final l()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, LE/v;->C0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 6
    .line 7
    invoke-virtual {v0}, Lx/v;->o()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, v0, Lx/v;->S:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lx/v;->m()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public final l0()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    iget-boolean v1, v0, Lx/v;->S:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lx/v;->o()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lx/v;->f()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lx/v;->s()V

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, v0, Lx/v;->S:Z
    :try_end_0
    .catch Lx/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :catch_0
    move-exception v0

    .line 27
    iget-boolean v1, p0, LE/v;->p0:Z

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    const/16 v1, 0x138b

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 v1, 0x138a

    .line 35
    .line 36
    :goto_0
    iget-object v2, v0, Lx/k;->l:Lo/n;

    .line 37
    .line 38
    iget-boolean v3, v0, Lx/k;->k:Z

    .line 39
    .line 40
    invoke-virtual {p0, v0, v2, v3, v1}, Lv/f;->g(Ljava/lang/Exception;Lo/n;ZI)Lv/m;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    throw v0
.end method

.method public final n()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx/v;->m()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-super {p0}, LE/v;->n()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
.end method

.method public final o()V
    .locals 3

    .line 1
    iget-object v0, p0, Lx/y;->M0:LR/y;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lx/y;->W0:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lx/y;->S0:Lo/n;

    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lx/y;->N0:Lx/v;

    .line 10
    .line 11
    invoke-virtual {v1}, Lx/v;->g()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    .line 13
    .line 14
    :try_start_1
    invoke-super {p0}, LE/v;->o()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, LE/v;->G0:Lv/g;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LR/y;->a(Lv/g;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    iget-object v2, p0, LE/v;->G0:Lv/g;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, LR/y;->a(Lv/g;)V

    .line 27
    .line 28
    .line 29
    throw v1

    .line 30
    :catchall_1
    move-exception v1

    .line 31
    :try_start_2
    invoke-super {p0}, LE/v;->o()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, LE/v;->G0:Lv/g;

    .line 35
    .line 36
    invoke-virtual {v0, v2}, LR/y;->a(Lv/g;)V

    .line 37
    .line 38
    .line 39
    throw v1

    .line 40
    :catchall_2
    move-exception v1

    .line 41
    iget-object v2, p0, LE/v;->G0:Lv/g;

    .line 42
    .line 43
    invoke-virtual {v0, v2}, LR/y;->a(Lv/g;)V

    .line 44
    .line 45
    .line 46
    throw v1
.end method

.method public final p(ZZ)V
    .locals 3

    .line 1
    new-instance p1, Lv/g;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LE/v;->G0:Lv/g;

    .line 7
    .line 8
    iget-object p2, p0, Lx/y;->M0:LR/y;

    .line 9
    .line 10
    iget-object v0, p2, LR/y;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, Lx/g;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p2, p1, v2}, Lx/g;-><init>(LR/y;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object p1, p0, Lv/f;->m:Lv/g0;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-boolean p1, p1, Lv/g0;->b:Z

    .line 29
    .line 30
    iget-object p2, p0, Lx/y;->N0:Lx/v;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-boolean p1, p2, Lx/v;->W:Z

    .line 35
    .line 36
    invoke-static {p1}, Lr/k;->g(Z)V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p2, Lx/v;->a0:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    iput-boolean p1, p2, Lx/v;->a0:Z

    .line 45
    .line 46
    invoke-virtual {p2}, Lx/v;->g()V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-boolean p1, p2, Lx/v;->a0:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    const/4 p1, 0x0

    .line 55
    iput-boolean p1, p2, Lx/v;->a0:Z

    .line 56
    .line 57
    invoke-virtual {p2}, Lx/v;->g()V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_0
    iget-object p1, p0, Lv/f;->o:Lw/j;

    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    iput-object p1, p2, Lx/v;->q:Lw/j;

    .line 66
    .line 67
    iget-object p1, p0, Lv/f;->p:Lr/q;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object p2, p2, Lx/v;->g:Lx/n;

    .line 73
    .line 74
    iput-object p1, p2, Lx/n;->I:Lr/q;

    .line 75
    .line 76
    return-void
.end method

.method public final q(JZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, LE/v;->q(JZ)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lx/y;->N0:Lx/v;

    .line 5
    .line 6
    invoke-virtual {p3}, Lx/v;->g()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Lx/y;->U0:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lx/y;->X0:Z

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lx/y;->V0:Z

    .line 16
    .line 17
    return-void
.end method

.method public final r()V
    .locals 4

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    iget-object v0, v0, Lx/v;->x:Lx/e;

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v1, v0, Lx/e;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-boolean v2, v0, Lx/e;->j:Z

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    iput-object v2, v0, Lx/e;->g:Lx/b;

    .line 16
    .line 17
    sget v2, Lr/w;->a:I

    .line 18
    .line 19
    const/16 v3, 0x17

    .line 20
    .line 21
    if-lt v2, v3, :cond_1

    .line 22
    .line 23
    iget-object v2, v0, Lx/e;->d:Lx/c;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    const-string v3, "audio"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroid/media/AudioManager;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3, v2}, Landroid/media/AudioManager;->unregisterAudioDeviceCallback(Landroid/media/AudioDeviceCallback;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v2, v0, Lx/e;->e:Lr/m;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 44
    .line 45
    .line 46
    iget-object v1, v0, Lx/e;->f:Lx/d;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    iget-object v2, v1, Lx/d;->a:Landroid/content/ContentResolver;

    .line 51
    .line 52
    invoke-virtual {v2, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    const/4 v1, 0x0

    .line 56
    iput-boolean v1, v0, Lx/e;->j:Z

    .line 57
    .line 58
    :cond_3
    :goto_0
    sget v0, Lr/w;->a:I

    .line 59
    .line 60
    const/16 v1, 0x23

    .line 61
    .line 62
    if-lt v0, v1, :cond_4

    .line 63
    .line 64
    iget-object v0, p0, Lx/y;->O0:LC/p;

    .line 65
    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    iget-object v1, v0, LC/p;->j:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v1, Ljava/util/HashSet;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 73
    .line 74
    .line 75
    iget-object v0, v0, LC/p;->l:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, Landroid/media/LoudnessCodecController;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-static {v0}, LE/a;->d(Landroid/media/LoudnessCodecController;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    return-void
.end method

.method public final s()V
    .locals 5

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lx/y;->X0:Z

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0}, LE/v;->G()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, LE/v;->k0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    .line 12
    .line 13
    :try_start_1
    iget-object v3, p0, LE/v;->N:LA/c;

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v3, v2}, LA/c;->J(LA/f;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    iput-object v2, p0, LE/v;->N:LA/c;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    iget-boolean v2, p0, Lx/y;->W0:Z

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    iput-boolean v1, p0, Lx/y;->W0:Z

    .line 28
    .line 29
    invoke-virtual {v0}, Lx/v;->u()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void

    .line 33
    :catchall_0
    move-exception v2

    .line 34
    goto :goto_1

    .line 35
    :catchall_1
    move-exception v3

    .line 36
    :try_start_2
    iget-object v4, p0, LE/v;->N:LA/c;

    .line 37
    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    invoke-virtual {v4, v2}, LA/c;->J(LA/f;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    iput-object v2, p0, LE/v;->N:LA/c;

    .line 44
    .line 45
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 46
    :goto_1
    iget-boolean v3, p0, Lx/y;->W0:Z

    .line 47
    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    iput-boolean v1, p0, Lx/y;->W0:Z

    .line 51
    .line 52
    invoke-virtual {v0}, Lx/v;->u()V

    .line 53
    .line 54
    .line 55
    :cond_3
    throw v2
.end method

.method public final s0(Lo/n;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lv/f;->m:Lv/g0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, v0, Lv/g0;->a:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lx/y;->x0(Lo/n;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    and-int/lit16 v2, v0, 0x200

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lv/f;->m:Lv/g0;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    iget v2, v2, Lv/g0;->a:I

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v2, v3, :cond_0

    .line 28
    .line 29
    and-int/lit16 v0, v0, 0x400

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    iget v0, p1, Lo/n;->F:I

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget v0, p1, Lo/n;->G:I

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    :cond_0
    return v1

    .line 42
    :cond_1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lx/v;->i(Lo/n;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    return v1

    .line 51
    :cond_2
    const/4 p1, 0x0

    .line 52
    return p1
.end method

.method public final t()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Lx/v;->r()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final t0(LE/k;Lo/n;)I
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-static {v2, v3, v3, v3}, Lv/f;->f(IIII)I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    iget-object v5, v1, Lo/n;->n:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lo/n;->n:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v5}, Lo/C;->i(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    invoke-static {v3, v3, v3, v3}, Lv/f;->f(IIII)I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    return v1

    .line 26
    :cond_0
    iget v5, v1, Lo/n;->L:I

    .line 27
    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    move v7, v2

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move v7, v3

    .line 33
    :goto_0
    const/4 v8, 0x2

    .line 34
    if-eqz v5, :cond_3

    .line 35
    .line 36
    if-ne v5, v8, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v5, v3

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    :goto_1
    move v5, v2

    .line 42
    :goto_2
    const/16 v9, 0x20

    .line 43
    .line 44
    const-string v11, "audio/raw"

    .line 45
    .line 46
    const/16 v12, 0x8

    .line 47
    .line 48
    const/4 v13, 0x4

    .line 49
    iget-object v14, v0, Lx/y;->N0:Lx/v;

    .line 50
    .line 51
    if-eqz v5, :cond_6

    .line 52
    .line 53
    if-eqz v7, :cond_5

    .line 54
    .line 55
    invoke-static {v11, v3, v3}, LE/D;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v15

    .line 63
    if-eqz v15, :cond_4

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    goto :goto_3

    .line 67
    :cond_4
    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, LE/q;

    .line 72
    .line 73
    :goto_3
    if-eqz v7, :cond_6

    .line 74
    .line 75
    :cond_5
    invoke-virtual {v0, v1}, Lx/y;->x0(Lo/n;)I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    invoke-virtual {v14, v1}, Lx/v;->i(Lo/n;)I

    .line 80
    .line 81
    .line 82
    move-result v15

    .line 83
    if-eqz v15, :cond_7

    .line 84
    .line 85
    invoke-static {v13, v12, v9, v7}, Lv/f;->f(IIII)I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    return v1

    .line 90
    :cond_6
    move v7, v3

    .line 91
    :cond_7
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v15

    .line 95
    if-eqz v15, :cond_9

    .line 96
    .line 97
    invoke-virtual {v14, v1}, Lx/v;->i(Lo/n;)I

    .line 98
    .line 99
    .line 100
    move-result v15

    .line 101
    if-eqz v15, :cond_8

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_8
    return v4

    .line 105
    :cond_9
    :goto_4
    iget v15, v1, Lo/n;->C:I

    .line 106
    .line 107
    iget v2, v1, Lo/n;->D:I

    .line 108
    .line 109
    move/from16 v17, v9

    .line 110
    .line 111
    new-instance v9, Lo/m;

    .line 112
    .line 113
    invoke-direct {v9}, Lo/m;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-static {v11}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    iput-object v10, v9, Lo/m;->m:Ljava/lang/String;

    .line 121
    .line 122
    iput v15, v9, Lo/m;->B:I

    .line 123
    .line 124
    iput v2, v9, Lo/m;->C:I

    .line 125
    .line 126
    iput v8, v9, Lo/m;->D:I

    .line 127
    .line 128
    new-instance v2, Lo/n;

    .line 129
    .line 130
    invoke-direct {v2, v9}, Lo/n;-><init>(Lo/m;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v14, v2}, Lx/v;->i(Lo/n;)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_15

    .line 138
    .line 139
    if-nez v6, :cond_a

    .line 140
    .line 141
    sget-object v2, LS0/Z;->n:LS0/Z;

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_a
    invoke-virtual {v14, v1}, Lx/v;->i(Lo/n;)I

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_c

    .line 149
    .line 150
    invoke-static {v11, v3, v3}, LE/D;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-eqz v6, :cond_b

    .line 159
    .line 160
    const/4 v10, 0x0

    .line 161
    goto :goto_5

    .line 162
    :cond_b
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    move-object v10, v2

    .line 167
    check-cast v10, LE/q;

    .line 168
    .line 169
    :goto_5
    if-eqz v10, :cond_c

    .line 170
    .line 171
    invoke-static {v10}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    goto :goto_6

    .line 176
    :cond_c
    move-object/from16 v2, p1

    .line 177
    .line 178
    invoke-static {v2, v1, v3, v3}, LE/D;->g(LE/k;Lo/n;ZZ)LS0/Z;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    :goto_6
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-eqz v6, :cond_d

    .line 187
    .line 188
    return v4

    .line 189
    :cond_d
    if-nez v5, :cond_e

    .line 190
    .line 191
    invoke-static {v8, v3, v3, v3}, Lv/f;->f(IIII)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    return v1

    .line 196
    :cond_e
    invoke-virtual {v2, v3}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    check-cast v4, LE/q;

    .line 201
    .line 202
    invoke-virtual {v4, v1}, LE/q;->d(Lo/n;)Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-nez v5, :cond_10

    .line 207
    .line 208
    const/4 v6, 0x1

    .line 209
    :goto_7
    iget v8, v2, LS0/Z;->m:I

    .line 210
    .line 211
    if-ge v6, v8, :cond_10

    .line 212
    .line 213
    invoke-virtual {v2, v6}, LS0/Z;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    check-cast v8, LE/q;

    .line 218
    .line 219
    invoke-virtual {v8, v1}, LE/q;->d(Lo/n;)Z

    .line 220
    .line 221
    .line 222
    move-result v9

    .line 223
    if-eqz v9, :cond_f

    .line 224
    .line 225
    move/from16 v16, v3

    .line 226
    .line 227
    move-object v4, v8

    .line 228
    const/4 v2, 0x1

    .line 229
    goto :goto_8

    .line 230
    :cond_f
    add-int/lit8 v6, v6, 0x1

    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_10
    move v2, v5

    .line 234
    const/16 v16, 0x1

    .line 235
    .line 236
    :goto_8
    if-eqz v2, :cond_11

    .line 237
    .line 238
    goto :goto_9

    .line 239
    :cond_11
    const/4 v13, 0x3

    .line 240
    :goto_9
    if-eqz v2, :cond_12

    .line 241
    .line 242
    invoke-virtual {v4, v1}, LE/q;->e(Lo/n;)Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_12

    .line 247
    .line 248
    const/16 v12, 0x10

    .line 249
    .line 250
    :cond_12
    iget-boolean v1, v4, LE/q;->g:Z

    .line 251
    .line 252
    if-eqz v1, :cond_13

    .line 253
    .line 254
    const/16 v1, 0x40

    .line 255
    .line 256
    goto :goto_a

    .line 257
    :cond_13
    move v1, v3

    .line 258
    :goto_a
    if-eqz v16, :cond_14

    .line 259
    .line 260
    const/16 v3, 0x80

    .line 261
    .line 262
    :cond_14
    or-int v2, v13, v12

    .line 263
    .line 264
    or-int/lit8 v2, v2, 0x20

    .line 265
    .line 266
    or-int/2addr v1, v2

    .line 267
    or-int/2addr v1, v3

    .line 268
    or-int/2addr v1, v7

    .line 269
    return v1

    .line 270
    :cond_15
    return v4
.end method

.method public final u()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lx/y;->z0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lx/v;->V:Z

    .line 8
    .line 9
    invoke-virtual {v0}, Lx/v;->o()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, v0, Lx/v;->g:Lx/n;

    .line 16
    .line 17
    invoke-virtual {v1}, Lx/n;->d()V

    .line 18
    .line 19
    .line 20
    iget-wide v2, v1, Lx/n;->x:J

    .line 21
    .line 22
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v2, v2, v4

    .line 28
    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget-object v1, v1, Lx/n;->e:Lx/m;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lx/m;->a()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v1}, Lx/n;->b()J

    .line 41
    .line 42
    .line 43
    move-result-wide v2

    .line 44
    iput-wide v2, v1, Lx/n;->z:J

    .line 45
    .line 46
    iget-object v1, v0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 47
    .line 48
    invoke-static {v1}, Lx/v;->p(Landroid/media/AudioTrack;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 53
    .line 54
    :goto_0
    iget-object v0, v0, Lx/v;->v:Landroid/media/AudioTrack;

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 57
    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public final x0(Lo/n;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lx/y;->N0:Lx/v;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lx/v;->h(Lo/n;)Lx/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-boolean v0, p1, Lx/f;->a:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    iget-boolean v0, p1, Lx/f;->b:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x600

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/16 v0, 0x200

    .line 21
    .line 22
    :goto_0
    iget-boolean p1, p1, Lx/f;->c:Z

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    or-int/lit16 p1, v0, 0x800

    .line 27
    .line 28
    return p1

    .line 29
    :cond_2
    return v0
.end method

.method public final y0(LE/q;Lo/n;)I
    .locals 1

    .line 1
    const-string v0, "OMX.google.raw.decoder"

    .line 2
    .line 3
    iget-object p1, p1, LE/q;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    sget p1, Lr/w;->a:I

    .line 12
    .line 13
    const/16 v0, 0x18

    .line 14
    .line 15
    if-ge p1, v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x17

    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lx/y;->L0:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {p1}, Lr/w;->I(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 p1, -0x1

    .line 30
    return p1

    .line 31
    :cond_1
    iget p1, p2, Lo/n;->o:I

    .line 32
    .line 33
    return p1
.end method

.method public final z0()V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Lx/y;->l()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, v0, Lx/y;->N0:Lx/v;

    .line 8
    .line 9
    iget-object v3, v2, Lx/v;->b:LC/p;

    .line 10
    .line 11
    invoke-virtual {v2}, Lx/v;->o()Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    iget-boolean v4, v2, Lx/v;->M:Z

    .line 18
    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    :cond_0
    const-wide/high16 v18, -0x8000000000000000L

    .line 22
    .line 23
    goto/16 :goto_3

    .line 24
    .line 25
    :cond_1
    iget-object v4, v2, Lx/v;->g:Lx/n;

    .line 26
    .line 27
    invoke-virtual {v4, v1}, Lx/n;->a(Z)J

    .line 28
    .line 29
    .line 30
    move-result-wide v7

    .line 31
    iget-object v1, v2, Lx/v;->t:Lx/p;

    .line 32
    .line 33
    invoke-virtual {v2}, Lx/v;->k()J

    .line 34
    .line 35
    .line 36
    move-result-wide v9

    .line 37
    iget v1, v1, Lx/p;->e:I

    .line 38
    .line 39
    invoke-static {v9, v10, v1}, Lr/w;->P(JI)J

    .line 40
    .line 41
    .line 42
    move-result-wide v9

    .line 43
    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(JJ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v7

    .line 47
    iget-object v1, v2, Lx/v;->h:Ljava/util/ArrayDeque;

    .line 48
    .line 49
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-nez v4, :cond_2

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    check-cast v4, Lx/q;

    .line 60
    .line 61
    iget-wide v9, v4, Lx/q;->c:J

    .line 62
    .line 63
    cmp-long v4, v7, v9

    .line 64
    .line 65
    if-ltz v4, :cond_2

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    check-cast v4, Lx/q;

    .line 72
    .line 73
    iput-object v4, v2, Lx/v;->B:Lx/q;

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    iget-object v4, v2, Lx/v;->B:Lx/q;

    .line 77
    .line 78
    iget-wide v9, v4, Lx/q;->c:J

    .line 79
    .line 80
    sub-long v11, v7, v9

    .line 81
    .line 82
    iget-object v4, v4, Lx/q;->a:Lo/F;

    .line 83
    .line 84
    iget v4, v4, Lo/F;->a:F

    .line 85
    .line 86
    invoke-static {v11, v12, v4}, Lr/w;->w(JF)J

    .line 87
    .line 88
    .line 89
    move-result-wide v7

    .line 90
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_6

    .line 95
    .line 96
    iget-object v1, v3, LC/p;->l:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v1, Lp/g;

    .line 99
    .line 100
    invoke-virtual {v1}, Lp/g;->a()Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    iget-wide v9, v1, Lp/g;->o:J

    .line 107
    .line 108
    const-wide/16 v13, 0x400

    .line 109
    .line 110
    cmp-long v4, v9, v13

    .line 111
    .line 112
    if-ltz v4, :cond_5

    .line 113
    .line 114
    iget-wide v9, v1, Lp/g;->n:J

    .line 115
    .line 116
    iget-object v4, v1, Lp/g;->j:Lp/f;

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    iget v13, v4, Lp/f;->k:I

    .line 122
    .line 123
    iget v4, v4, Lp/f;->b:I

    .line 124
    .line 125
    mul-int/2addr v13, v4

    .line 126
    mul-int/lit8 v13, v13, 0x2

    .line 127
    .line 128
    int-to-long v13, v13

    .line 129
    sub-long v13, v9, v13

    .line 130
    .line 131
    iget-object v4, v1, Lp/g;->h:Lp/b;

    .line 132
    .line 133
    iget v4, v4, Lp/b;->a:I

    .line 134
    .line 135
    iget-object v9, v1, Lp/g;->g:Lp/b;

    .line 136
    .line 137
    iget v9, v9, Lp/b;->a:I

    .line 138
    .line 139
    if-ne v4, v9, :cond_4

    .line 140
    .line 141
    iget-wide v9, v1, Lp/g;->o:J

    .line 142
    .line 143
    sget-object v17, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 144
    .line 145
    move-wide v15, v9

    .line 146
    invoke-static/range {v11 .. v17}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 147
    .line 148
    .line 149
    move-result-wide v11

    .line 150
    :cond_3
    const-wide/high16 v18, -0x8000000000000000L

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_4
    const-wide/high16 v18, -0x8000000000000000L

    .line 154
    .line 155
    int-to-long v5, v4

    .line 156
    mul-long/2addr v13, v5

    .line 157
    iget-wide v4, v1, Lp/g;->o:J

    .line 158
    .line 159
    int-to-long v9, v9

    .line 160
    mul-long v15, v4, v9

    .line 161
    .line 162
    sget-object v17, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 163
    .line 164
    invoke-static/range {v11 .. v17}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    .line 165
    .line 166
    .line 167
    move-result-wide v11

    .line 168
    goto :goto_1

    .line 169
    :cond_5
    const-wide/high16 v18, -0x8000000000000000L

    .line 170
    .line 171
    iget v1, v1, Lp/g;->c:F

    .line 172
    .line 173
    float-to-double v4, v1

    .line 174
    long-to-double v9, v11

    .line 175
    mul-double/2addr v4, v9

    .line 176
    double-to-long v11, v4

    .line 177
    :goto_1
    iget-object v1, v2, Lx/v;->B:Lx/q;

    .line 178
    .line 179
    iget-wide v4, v1, Lx/q;->b:J

    .line 180
    .line 181
    add-long/2addr v4, v11

    .line 182
    sub-long/2addr v11, v7

    .line 183
    iput-wide v11, v1, Lx/q;->d:J

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_6
    const-wide/high16 v18, -0x8000000000000000L

    .line 187
    .line 188
    iget-object v1, v2, Lx/v;->B:Lx/q;

    .line 189
    .line 190
    iget-wide v4, v1, Lx/q;->b:J

    .line 191
    .line 192
    add-long/2addr v4, v7

    .line 193
    iget-wide v6, v1, Lx/q;->d:J

    .line 194
    .line 195
    add-long/2addr v4, v6

    .line 196
    :goto_2
    iget-object v1, v3, LC/p;->k:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v1, Lx/A;

    .line 199
    .line 200
    iget-wide v6, v1, Lx/A;->q:J

    .line 201
    .line 202
    iget-object v1, v2, Lx/v;->t:Lx/p;

    .line 203
    .line 204
    iget v1, v1, Lx/p;->e:I

    .line 205
    .line 206
    invoke-static {v6, v7, v1}, Lr/w;->P(JI)J

    .line 207
    .line 208
    .line 209
    move-result-wide v8

    .line 210
    add-long/2addr v8, v4

    .line 211
    iget-wide v3, v2, Lx/v;->g0:J

    .line 212
    .line 213
    cmp-long v1, v6, v3

    .line 214
    .line 215
    if-lez v1, :cond_8

    .line 216
    .line 217
    iget-object v1, v2, Lx/v;->t:Lx/p;

    .line 218
    .line 219
    sub-long v3, v6, v3

    .line 220
    .line 221
    iget v1, v1, Lx/p;->e:I

    .line 222
    .line 223
    invoke-static {v3, v4, v1}, Lr/w;->P(JI)J

    .line 224
    .line 225
    .line 226
    move-result-wide v3

    .line 227
    iput-wide v6, v2, Lx/v;->g0:J

    .line 228
    .line 229
    iget-wide v5, v2, Lx/v;->h0:J

    .line 230
    .line 231
    add-long/2addr v5, v3

    .line 232
    iput-wide v5, v2, Lx/v;->h0:J

    .line 233
    .line 234
    iget-object v1, v2, Lx/v;->i0:Landroid/os/Handler;

    .line 235
    .line 236
    if-nez v1, :cond_7

    .line 237
    .line 238
    new-instance v1, Landroid/os/Handler;

    .line 239
    .line 240
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 241
    .line 242
    .line 243
    move-result-object v3

    .line 244
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 245
    .line 246
    .line 247
    iput-object v1, v2, Lx/v;->i0:Landroid/os/Handler;

    .line 248
    .line 249
    :cond_7
    iget-object v1, v2, Lx/v;->i0:Landroid/os/Handler;

    .line 250
    .line 251
    const/4 v3, 0x0

    .line 252
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    iget-object v1, v2, Lx/v;->i0:Landroid/os/Handler;

    .line 256
    .line 257
    new-instance v3, LB/r;

    .line 258
    .line 259
    const/16 v4, 0xa

    .line 260
    .line 261
    invoke-direct {v3, v2, v4}, LB/r;-><init>(Ljava/lang/Object;I)V

    .line 262
    .line 263
    .line 264
    const-wide/16 v4, 0x64

    .line 265
    .line 266
    invoke-virtual {v1, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 267
    .line 268
    .line 269
    goto :goto_4

    .line 270
    :goto_3
    move-wide/from16 v8, v18

    .line 271
    .line 272
    :cond_8
    :goto_4
    cmp-long v1, v8, v18

    .line 273
    .line 274
    if-eqz v1, :cond_a

    .line 275
    .line 276
    iget-boolean v1, v0, Lx/y;->V0:Z

    .line 277
    .line 278
    if-eqz v1, :cond_9

    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_9
    iget-wide v1, v0, Lx/y;->U0:J

    .line 282
    .line 283
    invoke-static {v1, v2, v8, v9}, Ljava/lang/Math;->max(JJ)J

    .line 284
    .line 285
    .line 286
    move-result-wide v8

    .line 287
    :goto_5
    iput-wide v8, v0, Lx/y;->U0:J

    .line 288
    .line 289
    const/4 v1, 0x0

    .line 290
    iput-boolean v1, v0, Lx/y;->V0:Z

    .line 291
    .line 292
    :cond_a
    return-void
.end method
