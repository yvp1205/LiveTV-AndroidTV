.class public abstract Ln0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Lr/w;->a:I

    .line 2
    .line 3
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    const-string v1, "OpusHead"

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Ln0/f;->a:[B

    .line 12
    .line 13
    return-void
.end method

.method public static a(ILr/o;)LL/X;
    .locals 10

    .line 1
    add-int/lit8 p0, p0, 0xc

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lr/o;->G(I)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    invoke-virtual {p1, p0}, Lr/o;->H(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Ln0/f;->b(Lr/o;)I

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-virtual {p1, v0}, Lr/o;->H(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lr/o;->u()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    and-int/lit16 v2, v1, 0x80

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lr/o;->H(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    and-int/lit8 v2, v1, 0x40

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {p1}, Lr/o;->u()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p1, v2}, Lr/o;->H(I)V

    .line 37
    .line 38
    .line 39
    :cond_1
    and-int/lit8 v1, v1, 0x20

    .line 40
    .line 41
    if-eqz v1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lr/o;->H(I)V

    .line 44
    .line 45
    .line 46
    :cond_2
    invoke-virtual {p1, p0}, Lr/o;->H(I)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, Ln0/f;->b(Lr/o;)I

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Lr/o;->u()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Lo/C;->e(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v0, "audio/mpeg"

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    const-string v0, "audio/vnd.dts"

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_6

    .line 75
    .line 76
    const-string v0, "audio/vnd.dts.hd"

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 v0, 0x4

    .line 86
    invoke-virtual {p1, v0}, Lr/o;->H(I)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lr/o;->w()J

    .line 90
    .line 91
    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p1}, Lr/o;->w()J

    .line 94
    .line 95
    .line 96
    move-result-wide v3

    .line 97
    invoke-virtual {p1, p0}, Lr/o;->H(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Ln0/f;->b(Lr/o;)I

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    move-wide v4, v3

    .line 105
    new-array v3, p0, [B

    .line 106
    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-virtual {p1, v3, v6, p0}, Lr/o;->f([BII)V

    .line 109
    .line 110
    .line 111
    move-wide p0, v0

    .line 112
    new-instance v1, LL/X;

    .line 113
    .line 114
    const-wide/16 v6, 0x0

    .line 115
    .line 116
    cmp-long v0, v4, v6

    .line 117
    .line 118
    const-wide/16 v8, -0x1

    .line 119
    .line 120
    if-lez v0, :cond_4

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    move-wide v4, v8

    .line 124
    :goto_0
    cmp-long v0, p0, v6

    .line 125
    .line 126
    if-lez v0, :cond_5

    .line 127
    .line 128
    move-wide v6, p0

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    move-wide v6, v8

    .line 131
    :goto_1
    invoke-direct/range {v1 .. v7}, LL/X;-><init>(Ljava/lang/String;[BJJ)V

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_6
    :goto_2
    new-instance v1, LL/X;

    .line 136
    .line 137
    const-wide/16 v4, -0x1

    .line 138
    .line 139
    const-wide/16 v6, -0x1

    .line 140
    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-direct/range {v1 .. v7}, LL/X;-><init>(Ljava/lang/String;[BJJ)V

    .line 143
    .line 144
    .line 145
    return-object v1
.end method

.method public static b(Lr/o;)I
    .locals 3

    .line 1
    invoke-virtual {p0}, Lr/o;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7f

    .line 6
    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 8
    .line 9
    and-int/2addr v0, v2

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lr/o;->u()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    shl-int/lit8 v1, v1, 0x7

    .line 17
    .line 18
    and-int/lit8 v2, v0, 0x7f

    .line 19
    .line 20
    or-int/2addr v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v1
.end method

.method public static c(I)I
    .locals 0

    .line 1
    shr-int/lit8 p0, p0, 0x18

    .line 2
    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 4
    .line 5
    return p0
.end method

.method public static d(Lr/o;)Ls/f;
    .locals 11

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lr/o;->G(I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lr/o;->h()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ln0/f;->c(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lr/o;->w()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p0}, Lr/o;->w()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    :goto_0
    move-wide v5, v0

    .line 25
    move-wide v7, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Lr/o;->o()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0}, Lr/o;->o()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :goto_1
    invoke-virtual {p0}, Lr/o;->w()J

    .line 37
    .line 38
    .line 39
    move-result-wide v9

    .line 40
    new-instance v4, Ls/f;

    .line 41
    .line 42
    invoke-direct/range {v4 .. v10}, Ls/f;-><init>(JJJ)V

    .line 43
    .line 44
    .line 45
    return-object v4
.end method

.method public static e(Lr/o;II)Landroid/util/Pair;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lr/o;->b:I

    .line 4
    .line 5
    :goto_0
    sub-int v2, v1, p1

    .line 6
    .line 7
    move/from16 v4, p2

    .line 8
    .line 9
    if-ge v2, v4, :cond_10

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Lr/o;->h()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x1

    .line 20
    if-lez v2, :cond_0

    .line 21
    .line 22
    move v7, v6

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move v7, v5

    .line 25
    :goto_1
    const-string v8, "childAtomSize must be positive"

    .line 26
    .line 27
    invoke-static {v8, v7}, LT/b;->e(Ljava/lang/String;Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Lr/o;->h()I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    const v8, 0x73696e66

    .line 35
    .line 36
    .line 37
    if-ne v7, v8, :cond_f

    .line 38
    .line 39
    add-int/lit8 v7, v1, 0x8

    .line 40
    .line 41
    const/4 v8, -0x1

    .line 42
    move v12, v5

    .line 43
    move v9, v8

    .line 44
    const/4 v10, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    :goto_2
    sub-int v13, v7, v1

    .line 47
    .line 48
    const/4 v14, 0x4

    .line 49
    if-ge v13, v2, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0, v7}, Lr/o;->G(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Lr/o;->h()I

    .line 55
    .line 56
    .line 57
    move-result v13

    .line 58
    invoke-virtual {v0}, Lr/o;->h()I

    .line 59
    .line 60
    .line 61
    move-result v15

    .line 62
    const/16 v16, 0x0

    .line 63
    .line 64
    const v3, 0x66726d61

    .line 65
    .line 66
    .line 67
    if-ne v15, v3, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, Lr/o;->h()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    goto :goto_3

    .line 78
    :cond_1
    const v3, 0x7363686d

    .line 79
    .line 80
    .line 81
    if-ne v15, v3, :cond_2

    .line 82
    .line 83
    invoke-virtual {v0, v14}, Lr/o;->H(I)V

    .line 84
    .line 85
    .line 86
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 87
    .line 88
    invoke-virtual {v0, v14, v3}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v11

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    const v3, 0x73636869

    .line 94
    .line 95
    .line 96
    if-ne v15, v3, :cond_3

    .line 97
    .line 98
    move v9, v7

    .line 99
    move v12, v13

    .line 100
    :cond_3
    :goto_3
    add-int/2addr v7, v13

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    const/16 v16, 0x0

    .line 103
    .line 104
    const-string v3, "cenc"

    .line 105
    .line 106
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    if-nez v3, :cond_6

    .line 111
    .line 112
    const-string v3, "cbc1"

    .line 113
    .line 114
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    if-nez v3, :cond_6

    .line 119
    .line 120
    const-string v3, "cens"

    .line 121
    .line 122
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v3

    .line 126
    if-nez v3, :cond_6

    .line 127
    .line 128
    const-string v3, "cbcs"

    .line 129
    .line 130
    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_5

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_5
    move-object/from16 v3, v16

    .line 138
    .line 139
    goto/16 :goto_b

    .line 140
    .line 141
    :cond_6
    :goto_4
    if-eqz v10, :cond_7

    .line 142
    .line 143
    move v3, v6

    .line 144
    goto :goto_5

    .line 145
    :cond_7
    move v3, v5

    .line 146
    :goto_5
    const-string v7, "frma atom is mandatory"

    .line 147
    .line 148
    invoke-static {v7, v3}, LT/b;->e(Ljava/lang/String;Z)V

    .line 149
    .line 150
    .line 151
    if-eq v9, v8, :cond_8

    .line 152
    .line 153
    move v3, v6

    .line 154
    goto :goto_6

    .line 155
    :cond_8
    move v3, v5

    .line 156
    :goto_6
    const-string v7, "schi atom is mandatory"

    .line 157
    .line 158
    invoke-static {v7, v3}, LT/b;->e(Ljava/lang/String;Z)V

    .line 159
    .line 160
    .line 161
    add-int/lit8 v3, v9, 0x8

    .line 162
    .line 163
    :goto_7
    sub-int v7, v3, v9

    .line 164
    .line 165
    if-ge v7, v12, :cond_d

    .line 166
    .line 167
    invoke-virtual {v0, v3}, Lr/o;->G(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v0}, Lr/o;->h()I

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    invoke-virtual {v0}, Lr/o;->h()I

    .line 175
    .line 176
    .line 177
    move-result v8

    .line 178
    const v13, 0x74656e63

    .line 179
    .line 180
    .line 181
    if-ne v8, v13, :cond_c

    .line 182
    .line 183
    invoke-virtual {v0}, Lr/o;->h()I

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    invoke-static {v3}, Ln0/f;->c(I)I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-virtual {v0, v6}, Lr/o;->H(I)V

    .line 192
    .line 193
    .line 194
    if-nez v3, :cond_9

    .line 195
    .line 196
    invoke-virtual {v0, v6}, Lr/o;->H(I)V

    .line 197
    .line 198
    .line 199
    move v14, v5

    .line 200
    move v15, v14

    .line 201
    goto :goto_8

    .line 202
    :cond_9
    invoke-virtual {v0}, Lr/o;->u()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    and-int/lit16 v7, v3, 0xf0

    .line 207
    .line 208
    shr-int/2addr v7, v14

    .line 209
    and-int/lit8 v3, v3, 0xf

    .line 210
    .line 211
    move v15, v3

    .line 212
    move v14, v7

    .line 213
    :goto_8
    invoke-virtual {v0}, Lr/o;->u()I

    .line 214
    .line 215
    .line 216
    move-result v3

    .line 217
    if-ne v3, v6, :cond_a

    .line 218
    .line 219
    move-object v3, v10

    .line 220
    move v10, v6

    .line 221
    goto :goto_9

    .line 222
    :cond_a
    move-object v3, v10

    .line 223
    move v10, v5

    .line 224
    :goto_9
    invoke-virtual {v0}, Lr/o;->u()I

    .line 225
    .line 226
    .line 227
    move-result v12

    .line 228
    const/16 v7, 0x10

    .line 229
    .line 230
    new-array v13, v7, [B

    .line 231
    .line 232
    invoke-virtual {v0, v13, v5, v7}, Lr/o;->f([BII)V

    .line 233
    .line 234
    .line 235
    if-eqz v10, :cond_b

    .line 236
    .line 237
    if-nez v12, :cond_b

    .line 238
    .line 239
    invoke-virtual {v0}, Lr/o;->u()I

    .line 240
    .line 241
    .line 242
    move-result v7

    .line 243
    new-array v8, v7, [B

    .line 244
    .line 245
    invoke-virtual {v0, v8, v5, v7}, Lr/o;->f([BII)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v16, v8

    .line 249
    .line 250
    :cond_b
    new-instance v9, Ln0/s;

    .line 251
    .line 252
    move-object v8, v3

    .line 253
    invoke-direct/range {v9 .. v16}, Ln0/s;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 254
    .line 255
    .line 256
    move-object v3, v9

    .line 257
    goto :goto_a

    .line 258
    :cond_c
    move-object v8, v10

    .line 259
    add-int/2addr v3, v7

    .line 260
    goto :goto_7

    .line 261
    :cond_d
    move-object v8, v10

    .line 262
    move-object/from16 v3, v16

    .line 263
    .line 264
    :goto_a
    if-eqz v3, :cond_e

    .line 265
    .line 266
    move v5, v6

    .line 267
    :cond_e
    const-string v6, "tenc atom is mandatory"

    .line 268
    .line 269
    invoke-static {v6, v5}, LT/b;->e(Ljava/lang/String;Z)V

    .line 270
    .line 271
    .line 272
    sget v5, Lr/w;->a:I

    .line 273
    .line 274
    invoke-static {v8, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    :goto_b
    if-eqz v3, :cond_f

    .line 279
    .line 280
    return-object v3

    .line 281
    :cond_f
    add-int/2addr v1, v2

    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :cond_10
    const/16 v16, 0x0

    .line 285
    .line 286
    return-object v16
.end method

.method public static f(Lr/o;IILjava/lang/String;Lo/k;Z)Ln0/d;
    .locals 51

    move-object/from16 v0, p0

    move-object/from16 v9, p3

    move-object/from16 v6, p4

    .line 1
    sget-object v10, LT/b;->f:[I

    sget-object v11, LT/b;->d:[I

    const/16 v12, 0xc

    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 2
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v13

    .line 3
    new-instance v7, Ln0/d;

    .line 4
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 5
    new-array v1, v13, [Ln0/s;

    iput-object v1, v7, Ln0/d;->c:Ljava/lang/Object;

    const/4 v14, 0x0

    .line 6
    iput v14, v7, Ln0/d;->b:I

    move v8, v14

    :goto_0
    if-ge v8, v13, :cond_9c

    .line 7
    iget v2, v0, Lr/o;->b:I

    .line 8
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v3

    if-lez v3, :cond_0

    const/4 v4, 0x1

    goto :goto_1

    :cond_0
    move v4, v14

    .line 9
    :goto_1
    const-string v5, "childAtomSize must be positive"

    invoke-static {v5, v4}, LT/b;->e(Ljava/lang/String;Z)V

    .line 10
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v4

    const v15, 0x61766331

    if-eq v4, v15, :cond_9b

    const v15, 0x61766333

    if-eq v4, v15, :cond_9b

    const v15, 0x656e6376

    if-eq v4, v15, :cond_9b

    const v15, 0x6d317620

    if-eq v4, v15, :cond_9b

    const v15, 0x6d703476

    if-eq v4, v15, :cond_9b

    const v15, 0x68766331

    if-eq v4, v15, :cond_9b

    const v15, 0x68657631

    if-eq v4, v15, :cond_9b

    const v15, 0x73323633

    if-eq v4, v15, :cond_9b

    const v15, 0x48323633

    if-eq v4, v15, :cond_9b

    const v15, 0x68323633

    if-eq v4, v15, :cond_9b

    const v15, 0x76703038

    if-eq v4, v15, :cond_9b

    const v15, 0x76703039

    if-eq v4, v15, :cond_9b

    const v15, 0x61763031

    if-eq v4, v15, :cond_9b

    const v15, 0x64766176

    if-eq v4, v15, :cond_9b

    const v15, 0x64766131

    if-eq v4, v15, :cond_9b

    const v15, 0x64766865

    if-eq v4, v15, :cond_9b

    const v15, 0x64766831

    if-ne v4, v15, :cond_1

    move/from16 v5, p2

    move v1, v4

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    move/from16 v22, v13

    move v15, v14

    :goto_2
    move/from16 v4, p1

    goto/16 :goto_64

    :cond_1
    const v15, 0x6d703461

    const-wide/16 v16, 0x0

    const v1, 0x61632d33

    const v14, 0x656e6361

    const v12, 0x616c6163

    if-eq v4, v15, :cond_c

    if-eq v4, v14, :cond_c

    if-eq v4, v1, :cond_c

    const v15, 0x65632d33

    if-eq v4, v15, :cond_c

    const v15, 0x61632d34

    if-eq v4, v15, :cond_c

    const v15, 0x6d6c7061

    if-eq v4, v15, :cond_c

    const v15, 0x64747363

    if-eq v4, v15, :cond_c

    const v15, 0x64747365

    if-eq v4, v15, :cond_c

    const v15, 0x64747368

    if-eq v4, v15, :cond_c

    const v15, 0x6474736c

    if-eq v4, v15, :cond_c

    const v15, 0x64747378

    if-eq v4, v15, :cond_c

    const v15, 0x73616d72

    if-eq v4, v15, :cond_c

    const v15, 0x73617762

    if-eq v4, v15, :cond_c

    const v15, 0x6c70636d

    if-eq v4, v15, :cond_c

    const v15, 0x736f7774

    if-eq v4, v15, :cond_c

    const v15, 0x74776f73

    if-eq v4, v15, :cond_c

    const v15, 0x2e6d7032

    if-eq v4, v15, :cond_c

    const v15, 0x2e6d7033

    if-eq v4, v15, :cond_c

    const v15, 0x6d686131

    if-eq v4, v15, :cond_c

    const v15, 0x6d686d31

    if-eq v4, v15, :cond_c

    if-eq v4, v12, :cond_c

    const v15, 0x616c6177

    if-eq v4, v15, :cond_c

    const v15, 0x756c6177

    if-eq v4, v15, :cond_c

    const v15, 0x4f707573

    if-eq v4, v15, :cond_c

    const v15, 0x664c6143

    if-eq v4, v15, :cond_c

    const v15, 0x69616d66

    if-ne v4, v15, :cond_2

    goto/16 :goto_8

    :cond_2
    const v1, 0x63363038

    const v5, 0x73747070

    const v12, 0x77767474

    const v14, 0x74783367

    const v15, 0x54544d4c

    if-eq v4, v15, :cond_6

    if-eq v4, v14, :cond_6

    if-eq v4, v12, :cond_6

    if-eq v4, v5, :cond_6

    if-ne v4, v1, :cond_3

    goto :goto_4

    :cond_3
    const v1, 0x6d657474

    if-ne v4, v1, :cond_5

    add-int/lit8 v5, v2, 0x10

    .line 11
    invoke-virtual {v0, v5}, Lr/o;->G(I)V

    if-ne v4, v1, :cond_4

    .line 12
    invoke-virtual {v0}, Lr/o;->p()Ljava/lang/String;

    .line 13
    invoke-virtual {v0}, Lr/o;->p()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 14
    new-instance v4, Lo/m;

    invoke-direct {v4}, Lo/m;-><init>()V

    .line 15
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lo/m;->a:Ljava/lang/String;

    .line 16
    invoke-static {v1}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v4, Lo/m;->m:Ljava/lang/String;

    .line 17
    new-instance v1, Lo/n;

    invoke-direct {v1, v4}, Lo/n;-><init>(Lo/m;)V

    .line 18
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    :cond_4
    :goto_3
    move/from16 v38, v2

    move/from16 v24, v3

    move/from16 v44, v8

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    move/from16 v22, v13

    const/4 v15, 0x0

    goto/16 :goto_65

    :cond_5
    const v1, 0x63616d6d

    if-ne v4, v1, :cond_4

    .line 19
    new-instance v1, Lo/m;

    invoke-direct {v1}, Lo/m;-><init>()V

    .line 20
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, Lo/m;->a:Ljava/lang/String;

    .line 21
    const-string v4, "application/x-camera-motion"

    .line 22
    invoke-static {v4}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v1, Lo/m;->m:Ljava/lang/String;

    .line 23
    new-instance v4, Lo/n;

    invoke-direct {v4, v1}, Lo/n;-><init>(Lo/m;)V

    .line 24
    iput-object v4, v7, Ln0/d;->d:Ljava/lang/Object;

    goto :goto_3

    :cond_6
    :goto_4
    add-int/lit8 v1, v2, 0x10

    .line 25
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 26
    const-string v1, "application/ttml+xml"

    const-wide v21, 0x7fffffffffffffffL

    if-ne v4, v15, :cond_7

    :goto_5
    move-wide/from16 v4, v21

    :goto_6
    const/4 v12, 0x0

    goto :goto_7

    :cond_7
    if-ne v4, v14, :cond_8

    add-int/lit8 v1, v3, -0x10

    .line 27
    new-array v4, v1, [B

    const/4 v5, 0x0

    .line 28
    invoke-virtual {v0, v4, v5, v1}, Lr/o;->f([BII)V

    .line 29
    invoke-static {v4}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v12

    .line 30
    const-string v1, "application/x-quicktime-tx3g"

    move-wide/from16 v4, v21

    goto :goto_7

    :cond_8
    if-ne v4, v12, :cond_9

    .line 31
    const-string v1, "application/x-mp4-vtt"

    goto :goto_5

    :cond_9
    if-ne v4, v5, :cond_a

    move-wide/from16 v4, v16

    goto :goto_6

    :cond_a
    const v1, 0x63363038

    if-ne v4, v1, :cond_b

    const/4 v1, 0x1

    .line 32
    iput v1, v7, Ln0/d;->b:I

    const-string v1, "application/x-mp4-cea-608"

    goto :goto_5

    .line 33
    :goto_7
    new-instance v14, Lo/m;

    invoke-direct {v14}, Lo/m;-><init>()V

    .line 34
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v15

    iput-object v15, v14, Lo/m;->a:Ljava/lang/String;

    .line 35
    invoke-static {v1}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v14, Lo/m;->m:Ljava/lang/String;

    .line 36
    iput-object v9, v14, Lo/m;->d:Ljava/lang/String;

    .line 37
    iput-wide v4, v14, Lo/m;->r:J

    .line 38
    iput-object v12, v14, Lo/m;->p:Ljava/util/List;

    .line 39
    new-instance v1, Lo/n;

    invoke-direct {v1, v14}, Lo/n;-><init>(Lo/m;)V

    .line 40
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    goto/16 :goto_3

    .line 41
    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_c
    :goto_8
    add-int/lit8 v15, v2, 0x10

    .line 42
    invoke-virtual {v0, v15}, Lr/o;->G(I)V

    const/4 v15, 0x6

    const/16 v12, 0x8

    if-eqz p5, :cond_d

    .line 43
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v37

    .line 44
    invoke-virtual {v0, v15}, Lr/o;->H(I)V

    move/from16 v1, v37

    goto :goto_9

    .line 45
    :cond_d
    invoke-virtual {v0, v12}, Lr/o;->H(I)V

    const/4 v1, 0x0

    :goto_9
    const/16 v14, 0x10

    const/16 v39, 0x15

    const/high16 v40, 0x10000000

    const/4 v12, 0x2

    if-eqz v1, :cond_e

    const/4 v15, 0x1

    if-ne v1, v15, :cond_f

    :cond_e
    move v15, v13

    goto/16 :goto_f

    :cond_f
    if-ne v1, v12, :cond_1a

    .line 46
    invoke-virtual {v0, v14}, Lr/o;->H(I)V

    .line 47
    invoke-virtual {v0}, Lr/o;->o()J

    move-result-wide v44

    invoke-static/range {v44 .. v45}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v44

    move v15, v13

    .line 48
    invoke-static/range {v44 .. v45}, Ljava/lang/Math;->round(D)J

    move-result-wide v12

    long-to-int v1, v12

    .line 49
    invoke-virtual {v0}, Lr/o;->y()I

    move-result v12

    const/4 v13, 0x4

    .line 50
    invoke-virtual {v0, v13}, Lr/o;->H(I)V

    .line 51
    invoke-virtual {v0}, Lr/o;->y()I

    move-result v13

    .line 52
    invoke-virtual {v0}, Lr/o;->y()I

    move-result v44

    and-int/lit8 v45, v44, 0x1

    if-eqz v45, :cond_10

    const/16 v45, 0x1

    goto :goto_a

    :cond_10
    const/16 v45, 0x0

    :goto_a
    and-int/lit8 v44, v44, 0x2

    if-eqz v44, :cond_11

    const/16 v44, 0x1

    goto :goto_b

    :cond_11
    const/16 v44, 0x0

    :goto_b
    if-nez v45, :cond_18

    const/16 v14, 0x8

    if-ne v13, v14, :cond_12

    const/4 v13, 0x3

    goto :goto_d

    :cond_12
    const/16 v14, 0x10

    if-ne v13, v14, :cond_14

    if-eqz v44, :cond_13

    move/from16 v13, v40

    goto :goto_c

    :cond_13
    const/4 v13, 0x2

    :goto_c
    const/16 v14, 0x8

    goto :goto_d

    :cond_14
    const/16 v14, 0x18

    if-ne v13, v14, :cond_16

    if-eqz v44, :cond_15

    const/high16 v13, 0x50000000

    goto :goto_c

    :cond_15
    move/from16 v13, v39

    goto :goto_c

    :cond_16
    const/16 v14, 0x20

    if-ne v13, v14, :cond_19

    if-eqz v44, :cond_17

    const/high16 v13, 0x60000000

    goto :goto_c

    :cond_17
    const/16 v13, 0x16

    goto :goto_c

    :cond_18
    const/16 v14, 0x20

    if-ne v13, v14, :cond_19

    const/4 v13, 0x4

    goto :goto_c

    :cond_19
    const/4 v13, -0x1

    goto :goto_c

    .line 53
    :goto_d
    invoke-virtual {v0, v14}, Lr/o;->H(I)V

    move/from16 v44, v8

    const/4 v14, 0x0

    :goto_e
    const v8, 0x69616d66

    goto :goto_10

    :cond_1a
    move/from16 v38, v2

    move/from16 v24, v3

    move/from16 v44, v8

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    move/from16 v22, v13

    const/4 v15, 0x0

    goto/16 :goto_63

    .line 54
    :goto_f
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v12

    const/4 v13, 0x6

    .line 55
    invoke-virtual {v0, v13}, Lr/o;->H(I)V

    .line 56
    invoke-virtual {v0}, Lr/o;->v()I

    move-result v13

    .line 57
    iget v14, v0, Lr/o;->b:I

    const/16 v43, 0x4

    add-int/lit8 v14, v14, -0x4

    .line 58
    invoke-virtual {v0, v14}, Lr/o;->G(I)V

    .line 59
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v14

    move/from16 v44, v8

    const/4 v8, 0x1

    if-ne v1, v8, :cond_1b

    const/16 v1, 0x10

    .line 60
    invoke-virtual {v0, v1}, Lr/o;->H(I)V

    :cond_1b
    move v1, v13

    const/4 v13, -0x1

    goto :goto_e

    :goto_10
    if-ne v4, v8, :cond_1c

    const/4 v1, -0x1

    const/4 v12, -0x1

    .line 61
    :cond_1c
    iget v8, v0, Lr/o;->b:I

    move/from16 v45, v1

    const v1, 0x656e6361

    if-ne v4, v1, :cond_1f

    .line 62
    invoke-static {v0, v2, v3}, Ln0/f;->e(Lr/o;II)Landroid/util/Pair;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 63
    iget-object v4, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-nez v6, :cond_1d

    move/from16 v38, v2

    const/16 v47, 0x0

    goto :goto_11

    :cond_1d
    move/from16 v38, v2

    .line 64
    iget-object v2, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ln0/s;

    iget-object v2, v2, Ln0/s;->b:Ljava/lang/String;

    invoke-virtual {v6, v2}, Lo/k;->d(Ljava/lang/String;)Lo/k;

    move-result-object v2

    move-object/from16 v47, v2

    .line 65
    :goto_11
    iget-object v2, v7, Ln0/d;->c:Ljava/lang/Object;

    check-cast v2, [Ln0/s;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ln0/s;

    aput-object v1, v2, v44

    move-object/from16 v2, v47

    goto :goto_12

    :cond_1e
    move/from16 v38, v2

    move-object v2, v6

    .line 66
    :goto_12
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    goto :goto_13

    :cond_1f
    move/from16 v38, v2

    move-object v2, v6

    .line 67
    :goto_13
    const-string v1, "audio/mhm1"

    const-string v47, "audio/ac4"

    const-string v48, "audio/eac3"

    const-string v49, "audio/ac3"

    const v6, 0x61632d33

    if-ne v4, v6, :cond_20

    move-object/from16 v4, v49

    goto/16 :goto_17

    :cond_20
    const v6, 0x65632d33

    if-ne v4, v6, :cond_21

    move-object/from16 v4, v48

    goto/16 :goto_17

    :cond_21
    const v6, 0x61632d34

    if-ne v4, v6, :cond_22

    move-object/from16 v4, v47

    goto/16 :goto_17

    :cond_22
    const v6, 0x64747363

    if-ne v4, v6, :cond_23

    .line 68
    const-string v4, "audio/vnd.dts"

    goto/16 :goto_17

    :cond_23
    const v6, 0x64747368

    if-eq v4, v6, :cond_38

    const v6, 0x6474736c

    if-ne v4, v6, :cond_24

    goto/16 :goto_16

    :cond_24
    const v6, 0x64747365

    if-ne v4, v6, :cond_25

    .line 69
    const-string v4, "audio/vnd.dts.hd;profile=lbr"

    goto/16 :goto_17

    :cond_25
    const v6, 0x64747378

    if-ne v4, v6, :cond_26

    .line 70
    const-string v4, "audio/vnd.dts.uhd;profile=p2"

    goto/16 :goto_17

    :cond_26
    const v6, 0x73616d72

    if-ne v4, v6, :cond_27

    .line 71
    const-string v4, "audio/3gpp"

    goto/16 :goto_17

    :cond_27
    const v6, 0x73617762

    if-ne v4, v6, :cond_28

    .line 72
    const-string v4, "audio/amr-wb"

    goto/16 :goto_17

    .line 73
    :cond_28
    const-string v6, "audio/raw"

    move-object/from16 v31, v6

    const v6, 0x736f7774

    if-ne v4, v6, :cond_29

    :goto_14
    move-object/from16 v4, v31

    const/4 v13, 0x2

    goto/16 :goto_17

    :cond_29
    const v6, 0x74776f73

    if-ne v4, v6, :cond_2a

    move-object/from16 v4, v31

    move/from16 v13, v40

    goto/16 :goto_17

    :cond_2a
    const v6, 0x6c70636d

    if-ne v4, v6, :cond_2c

    const/4 v6, -0x1

    if-ne v13, v6, :cond_2b

    goto :goto_14

    :cond_2b
    move-object/from16 v4, v31

    goto/16 :goto_17

    :cond_2c
    const v6, 0x2e6d7032

    if-eq v4, v6, :cond_37

    const v6, 0x2e6d7033

    if-ne v4, v6, :cond_2d

    goto :goto_15

    :cond_2d
    const v6, 0x6d686131

    if-ne v4, v6, :cond_2e

    .line 74
    const-string v4, "audio/mha1"

    goto :goto_17

    :cond_2e
    const v6, 0x6d686d31

    if-ne v4, v6, :cond_2f

    move-object v4, v1

    goto :goto_17

    :cond_2f
    const v6, 0x616c6163

    if-ne v4, v6, :cond_30

    .line 75
    const-string v4, "audio/alac"

    goto :goto_17

    :cond_30
    const v6, 0x616c6177

    if-ne v4, v6, :cond_31

    .line 76
    const-string v4, "audio/g711-alaw"

    goto :goto_17

    :cond_31
    const v6, 0x756c6177

    if-ne v4, v6, :cond_32

    .line 77
    const-string v4, "audio/g711-mlaw"

    goto :goto_17

    :cond_32
    const v6, 0x4f707573

    if-ne v4, v6, :cond_33

    .line 78
    const-string v4, "audio/opus"

    goto :goto_17

    :cond_33
    const v6, 0x664c6143

    if-ne v4, v6, :cond_34

    .line 79
    const-string v4, "audio/flac"

    goto :goto_17

    :cond_34
    const v6, 0x6d6c7061

    if-ne v4, v6, :cond_35

    .line 80
    const-string v4, "audio/true-hd"

    goto :goto_17

    :cond_35
    const v6, 0x69616d66

    if-ne v4, v6, :cond_36

    .line 81
    const-string v4, "audio/iamf"

    goto :goto_17

    :cond_36
    const/4 v4, 0x0

    goto :goto_17

    .line 82
    :cond_37
    :goto_15
    const-string v4, "audio/mpeg"

    goto :goto_17

    .line 83
    :cond_38
    :goto_16
    const-string v4, "audio/vnd.dts.hd"

    :goto_17
    move-object v6, v4

    move-object/from16 v20, v10

    move-object/from16 v21, v11

    move/from16 v22, v15

    move/from16 v4, v45

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v23, 0x0

    :goto_18
    sub-int v15, v8, v38

    if-ge v15, v3, :cond_98

    .line 84
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    .line 85
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v15

    move/from16 v24, v3

    if-lez v15, :cond_39

    const/4 v3, 0x1

    goto :goto_19

    :cond_39
    const/4 v3, 0x0

    .line 86
    :goto_19
    invoke-static {v5, v3}, LT/b;->e(Ljava/lang/String;Z)V

    .line 87
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v3

    move/from16 v25, v13

    const v13, 0x6d686143

    if-ne v3, v13, :cond_3d

    add-int/lit8 v3, v8, 0x8

    .line 88
    invoke-virtual {v0, v3}, Lr/o;->G(I)V

    const/4 v3, 0x1

    .line 89
    invoke-virtual {v0, v3}, Lr/o;->H(I)V

    .line 90
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v10

    .line 91
    invoke-virtual {v0, v3}, Lr/o;->H(I)V

    .line 92
    invoke-static {v6, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3a

    .line 93
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v10, "mhm1.%02X"

    invoke-static {v10, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    :goto_1a
    move-object v10, v3

    goto :goto_1b

    .line 94
    :cond_3a
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v10, "mha1.%02X"

    invoke-static {v10, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_1a

    .line 95
    :goto_1b
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v3

    .line 96
    new-array v13, v3, [B

    move-object/from16 v26, v1

    const/4 v1, 0x0

    .line 97
    invoke-virtual {v0, v13, v1, v3}, Lr/o;->f([BII)V

    if-nez v11, :cond_3b

    .line 98
    invoke-static {v13}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v3

    move-object v11, v3

    goto :goto_1c

    .line 99
    :cond_3b
    invoke-interface {v11, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    invoke-static {v13, v3}, LS0/I;->o(Ljava/lang/Object;Ljava/lang/Object;)LS0/Z;

    move-result-object v1

    move-object v11, v1

    :cond_3c
    :goto_1c
    move-object/from16 v29, v6

    move-object/from16 v30, v11

    move v11, v15

    const/4 v15, 0x0

    const/16 v41, 0x3

    const/16 v42, 0x8

    const/16 v46, 0x2

    move-object v6, v5

    goto/16 :goto_62

    :cond_3d
    move-object/from16 v26, v1

    const v1, 0x6d686150

    if-ne v3, v1, :cond_3f

    add-int/lit8 v1, v8, 0x8

    .line 100
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 101
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v1

    if-lez v1, :cond_3c

    .line 102
    new-array v3, v1, [B

    const/4 v13, 0x0

    .line 103
    invoke-virtual {v0, v3, v13, v1}, Lr/o;->f([BII)V

    if-nez v11, :cond_3e

    .line 104
    invoke-static {v3}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v11

    goto :goto_1c

    .line 105
    :cond_3e
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B

    invoke-static {v1, v3}, LS0/I;->o(Ljava/lang/Object;Ljava/lang/Object;)LS0/Z;

    move-result-object v11

    goto :goto_1c

    :cond_3f
    const v13, 0x65736473

    if-eq v3, v13, :cond_8b

    if-eqz p5, :cond_40

    const v13, 0x77617665

    if-ne v3, v13, :cond_40

    move-object/from16 v32, v5

    move-object/from16 v29, v6

    move/from16 v37, v8

    move-object/from16 v31, v10

    move-object/from16 v30, v11

    move/from16 v35, v15

    const v1, 0x65736473

    const v6, 0x616c6163

    const/16 v10, 0xc

    const/4 v13, 0x4

    const/16 v15, 0x10

    const/16 v41, 0x3

    const/16 v42, 0x8

    const/16 v46, 0x2

    goto/16 :goto_52

    :cond_40
    const v13, 0x64616333

    if-ne v3, v13, :cond_42

    add-int/lit8 v3, v8, 0x8

    .line 106
    invoke-virtual {v0, v3}, Lr/o;->G(I)V

    .line 107
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    .line 108
    new-instance v13, LT/K;

    invoke-direct {v13}, LT/K;-><init>()V

    .line 109
    invoke-virtual {v13, v0}, LT/K;->o(Lr/o;)V

    const/4 v1, 0x2

    .line 110
    invoke-virtual {v13, v1}, LT/K;->i(I)I

    move-result v28

    .line 111
    aget v1, v21, v28

    move-object/from16 v29, v6

    const/16 v6, 0x8

    .line 112
    invoke-virtual {v13, v6}, LT/K;->t(I)V

    const/4 v6, 0x3

    .line 113
    invoke-virtual {v13, v6}, LT/K;->i(I)I

    move-result v28

    aget v6, v20, v28

    move/from16 v28, v6

    const/4 v6, 0x1

    .line 114
    invoke-virtual {v13, v6}, LT/K;->i(I)I

    move-result v30

    if-eqz v30, :cond_41

    add-int/lit8 v6, v28, 0x1

    :goto_1d
    move-object/from16 v30, v11

    const/4 v11, 0x5

    goto :goto_1e

    :cond_41
    move/from16 v6, v28

    goto :goto_1d

    .line 115
    :goto_1e
    invoke-virtual {v13, v11}, LT/K;->i(I)I

    move-result v11

    .line 116
    sget-object v27, LT/b;->g:[I

    aget v11, v27, v11

    mul-int/lit16 v11, v11, 0x3e8

    .line 117
    invoke-virtual {v13}, LT/K;->c()V

    .line 118
    invoke-virtual {v13}, LT/K;->f()I

    move-result v13

    invoke-virtual {v0, v13}, Lr/o;->G(I)V

    .line 119
    new-instance v13, Lo/m;

    invoke-direct {v13}, Lo/m;-><init>()V

    .line 120
    iput-object v3, v13, Lo/m;->a:Ljava/lang/String;

    .line 121
    invoke-static/range {v49 .. v49}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v13, Lo/m;->m:Ljava/lang/String;

    .line 122
    iput v6, v13, Lo/m;->B:I

    .line 123
    iput v1, v13, Lo/m;->C:I

    .line 124
    iput-object v2, v13, Lo/m;->q:Lo/k;

    .line 125
    iput-object v9, v13, Lo/m;->d:Ljava/lang/String;

    .line 126
    iput v11, v13, Lo/m;->h:I

    .line 127
    iput v11, v13, Lo/m;->i:I

    .line 128
    new-instance v1, Lo/n;

    invoke-direct {v1, v13}, Lo/n;-><init>(Lo/m;)V

    .line 129
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    move-object/from16 v32, v5

    move/from16 v37, v8

    move-object/from16 v31, v10

    :goto_1f
    move/from16 v35, v15

    const v6, 0x616c6163

    const/16 v10, 0xc

    const/4 v13, 0x4

    const/16 v15, 0x10

    const/16 v41, 0x3

    const/16 v42, 0x8

    :goto_20
    const/16 v46, 0x2

    goto/16 :goto_4e

    :cond_42
    move-object/from16 v29, v6

    move-object/from16 v30, v11

    const v1, 0x64656333

    const/16 v6, 0xa

    const/16 v11, 0xd

    if-ne v3, v1, :cond_47

    add-int/lit8 v1, v8, 0x8

    .line 130
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 131
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    .line 132
    new-instance v3, LT/K;

    invoke-direct {v3}, LT/K;-><init>()V

    .line 133
    invoke-virtual {v3, v0}, LT/K;->o(Lr/o;)V

    .line 134
    invoke-virtual {v3, v11}, LT/K;->i(I)I

    move-result v11

    mul-int/lit16 v11, v11, 0x3e8

    const/4 v13, 0x3

    .line 135
    invoke-virtual {v3, v13}, LT/K;->t(I)V

    const/4 v13, 0x2

    .line 136
    invoke-virtual {v3, v13}, LT/K;->i(I)I

    move-result v27

    .line 137
    aget v13, v21, v27

    .line 138
    invoke-virtual {v3, v6}, LT/K;->t(I)V

    const/4 v6, 0x3

    .line 139
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v27

    aget v27, v20, v27

    const/4 v6, 0x1

    .line 140
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v18

    if-eqz v18, :cond_43

    add-int/lit8 v27, v27, 0x1

    :cond_43
    const/4 v6, 0x3

    .line 141
    invoke-virtual {v3, v6}, LT/K;->t(I)V

    const/4 v6, 0x4

    .line 142
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v28

    const/4 v6, 0x1

    .line 143
    invoke-virtual {v3, v6}, LT/K;->t(I)V

    move-object/from16 v31, v10

    if-lez v28, :cond_45

    const/4 v10, 0x6

    .line 144
    invoke-virtual {v3, v10}, LT/K;->t(I)V

    .line 145
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v10

    if-eqz v10, :cond_44

    add-int/lit8 v27, v27, 0x2

    .line 146
    :cond_44
    invoke-virtual {v3, v6}, LT/K;->t(I)V

    :cond_45
    move/from16 v10, v27

    .line 147
    invoke-virtual {v3}, LT/K;->b()I

    move-result v6

    move-object/from16 v32, v5

    const/4 v5, 0x7

    if-le v6, v5, :cond_46

    .line 148
    invoke-virtual {v3, v5}, LT/K;->t(I)V

    const/4 v6, 0x1

    .line 149
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v5

    if-eqz v5, :cond_46

    .line 150
    const-string v5, "audio/eac3-joc"

    goto :goto_21

    :cond_46
    move-object/from16 v5, v48

    .line 151
    :goto_21
    invoke-virtual {v3}, LT/K;->c()V

    .line 152
    invoke-virtual {v3}, LT/K;->f()I

    move-result v3

    invoke-virtual {v0, v3}, Lr/o;->G(I)V

    .line 153
    new-instance v3, Lo/m;

    invoke-direct {v3}, Lo/m;-><init>()V

    .line 154
    iput-object v1, v3, Lo/m;->a:Ljava/lang/String;

    .line 155
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v3, Lo/m;->m:Ljava/lang/String;

    .line 156
    iput v10, v3, Lo/m;->B:I

    .line 157
    iput v13, v3, Lo/m;->C:I

    .line 158
    iput-object v2, v3, Lo/m;->q:Lo/k;

    .line 159
    iput-object v9, v3, Lo/m;->d:Ljava/lang/String;

    .line 160
    iput v11, v3, Lo/m;->i:I

    .line 161
    new-instance v1, Lo/n;

    invoke-direct {v1, v3}, Lo/n;-><init>(Lo/m;)V

    .line 162
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    move/from16 v37, v8

    goto/16 :goto_1f

    :cond_47
    move-object/from16 v32, v5

    move-object/from16 v31, v10

    const v1, 0x64616334

    const/16 v5, 0x9

    if-ne v3, v1, :cond_7f

    add-int/lit8 v1, v8, 0x8

    .line 163
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 164
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    .line 165
    new-instance v3, LT/K;

    invoke-direct {v3}, LT/K;-><init>()V

    .line 166
    invoke-virtual {v3, v0}, LT/K;->o(Lr/o;)V

    .line 167
    invoke-virtual {v3}, LT/K;->b()I

    move-result v10

    const/4 v13, 0x3

    .line 168
    invoke-virtual {v3, v13}, LT/K;->i(I)I

    move-result v11

    const/4 v13, 0x1

    if-gt v11, v13, :cond_7e

    const/4 v6, 0x7

    .line 169
    invoke-virtual {v3, v6}, LT/K;->i(I)I

    move-result v13

    .line 170
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v6

    if-eqz v6, :cond_48

    const v6, 0xbb80

    :goto_22
    move/from16 v34, v10

    const/4 v10, 0x4

    goto :goto_23

    :cond_48
    const v6, 0xac44

    goto :goto_22

    .line 171
    :goto_23
    invoke-virtual {v3, v10}, LT/K;->t(I)V

    .line 172
    invoke-virtual {v3, v5}, LT/K;->i(I)I

    move-result v5

    const/4 v10, 0x1

    if-le v13, v10, :cond_4a

    if-eqz v11, :cond_49

    .line 173
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v10

    if-eqz v10, :cond_4a

    const/16 v10, 0x10

    .line 174
    invoke-virtual {v3, v10}, LT/K;->t(I)V

    .line 175
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v10

    if-eqz v10, :cond_4a

    const/16 v10, 0x80

    .line 176
    invoke-virtual {v3, v10}, LT/K;->t(I)V

    goto :goto_24

    .line 177
    :cond_49
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_4a
    :goto_24
    const/16 v10, 0x42

    const/4 v13, 0x1

    if-ne v11, v13, :cond_4c

    .line 178
    invoke-virtual {v3}, LT/K;->b()I

    move-result v13

    if-lt v13, v10, :cond_4b

    .line 179
    invoke-virtual {v3, v10}, LT/K;->t(I)V

    .line 180
    invoke-virtual {v3}, LT/K;->c()V

    goto :goto_25

    .line 181
    :cond_4b
    const-string v0, "Invalid AC-4 DSI bitrate."

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 182
    :cond_4c
    :goto_25
    new-instance v13, LT/d;

    .line 183
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    const/4 v10, 0x1

    .line 184
    iput-boolean v10, v13, LT/d;->d:Z

    const/4 v10, -0x1

    .line 185
    iput v10, v13, LT/d;->a:I

    .line 186
    iput v10, v13, LT/d;->b:I

    const/4 v10, 0x1

    .line 187
    iput-boolean v10, v13, LT/d;->e:Z

    const/4 v10, 0x2

    .line 188
    iput v10, v13, LT/d;->c:I

    const/4 v10, 0x0

    .line 189
    iput v10, v13, LT/d;->f:I

    move/from16 v35, v15

    const/4 v10, 0x0

    :goto_26
    if-ge v10, v5, :cond_72

    if-nez v11, :cond_4d

    .line 190
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v5

    const/4 v15, 0x5

    .line 191
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v28

    .line 192
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v36

    move/from16 v37, v8

    move/from16 v15, v36

    const/4 v8, 0x0

    const/16 v40, 0x0

    move/from16 v36, v5

    move/from16 v5, v28

    const/16 v28, 0x0

    :goto_27
    move/from16 v45, v4

    goto :goto_2b

    :cond_4d
    move/from16 v36, v5

    const/16 v15, 0x8

    .line 193
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v5

    move/from16 v37, v8

    .line 194
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v8

    const/16 v15, 0xff

    if-ne v8, v15, :cond_4e

    const/16 v15, 0x10

    .line 195
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v40

    add-int v40, v40, v8

    :goto_28
    const/4 v8, 0x2

    goto :goto_29

    :cond_4e
    move/from16 v40, v8

    goto :goto_28

    :goto_29
    if-le v5, v8, :cond_4f

    mul-int/lit8 v5, v40, 0x8

    .line 196
    invoke-virtual {v3, v5}, LT/K;->t(I)V

    add-int/lit8 v10, v10, 0x1

    move/from16 v5, v36

    move/from16 v8, v37

    goto :goto_26

    .line 197
    :cond_4f
    invoke-virtual {v3}, LT/K;->b()I

    move-result v8

    sub-int v8, v34, v8

    const/16 v42, 0x8

    div-int/lit8 v8, v8, 0x8

    move/from16 v36, v5

    const/4 v15, 0x5

    .line 198
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v5

    const/16 v15, 0x1f

    if-ne v5, v15, :cond_50

    const/4 v15, 0x1

    goto :goto_2a

    :cond_50
    const/4 v15, 0x0

    :goto_2a
    move/from16 v28, v8

    move/from16 v8, v40

    move/from16 v40, v15

    move/from16 v15, v36

    const/16 v36, 0x0

    goto :goto_27

    :goto_2b
    if-nez v36, :cond_51

    if-nez v40, :cond_51

    const/4 v4, 0x6

    if-ne v5, v4, :cond_51

    move/from16 v50, v12

    move/from16 v33, v15

    const/4 v4, 0x1

    goto/16 :goto_3f

    :cond_51
    move/from16 v50, v12

    const/4 v4, 0x3

    .line 199
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v12

    iput v12, v13, LT/d;->f:I

    .line 200
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_52

    const/4 v4, 0x5

    .line 201
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    :cond_52
    const/4 v4, 0x2

    .line 202
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    const/4 v12, 0x1

    if-ne v11, v12, :cond_53

    if-eq v15, v12, :cond_54

    if-ne v15, v4, :cond_53

    goto :goto_2d

    :cond_53
    :goto_2c
    const/4 v4, 0x5

    goto :goto_2e

    .line 203
    :cond_54
    :goto_2d
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    goto :goto_2c

    .line 204
    :goto_2e
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    const/16 v4, 0xa

    .line 205
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    if-ne v11, v12, :cond_5b

    if-lez v15, :cond_55

    .line 206
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    iput-boolean v4, v13, LT/d;->d:Z

    .line 207
    :cond_55
    iget-boolean v4, v13, LT/d;->d:Z

    if-eqz v4, :cond_5a

    if-eq v15, v12, :cond_56

    const/4 v4, 0x2

    if-ne v15, v4, :cond_57

    :cond_56
    const/4 v4, 0x5

    goto :goto_30

    :cond_57
    :goto_2f
    const/16 v12, 0x18

    goto :goto_31

    .line 208
    :goto_30
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v12

    if-ltz v12, :cond_58

    const/16 v4, 0xf

    if-gt v12, v4, :cond_58

    .line 209
    iput v12, v13, LT/d;->a:I

    :cond_58
    const/16 v4, 0xb

    if-lt v12, v4, :cond_59

    const/16 v4, 0xe

    if-gt v12, v4, :cond_59

    .line 210
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    iput-boolean v4, v13, LT/d;->e:Z

    const/4 v4, 0x2

    .line 211
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v12

    iput v12, v13, LT/d;->c:I

    goto :goto_2f

    :cond_59
    const/4 v4, 0x2

    goto :goto_2f

    .line 212
    :goto_31
    invoke-virtual {v3, v12}, LT/K;->t(I)V

    :goto_32
    const/4 v12, 0x1

    goto :goto_33

    :cond_5a
    const/4 v4, 0x2

    goto :goto_32

    :goto_33
    if-eq v15, v12, :cond_5c

    if-ne v15, v4, :cond_5b

    goto :goto_34

    :cond_5b
    move/from16 v33, v15

    goto :goto_36

    .line 213
    :cond_5c
    :goto_34
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v12

    if-eqz v12, :cond_5d

    .line 214
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v12

    if-eqz v12, :cond_5d

    .line 215
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    .line 216
    :cond_5d
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_5b

    .line 217
    invoke-virtual {v3}, LT/K;->s()V

    const/16 v4, 0x8

    .line 218
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v12

    move/from16 v33, v15

    const/4 v15, 0x0

    :goto_35
    if-ge v15, v12, :cond_5e

    .line 219
    invoke-virtual {v3, v4}, LT/K;->t(I)V

    add-int/lit8 v15, v15, 0x1

    const/16 v4, 0x8

    goto :goto_35

    :cond_5e
    :goto_36
    if-nez v36, :cond_66

    if-eqz v40, :cond_5f

    goto/16 :goto_3d

    .line 220
    :cond_5f
    invoke-virtual {v3}, LT/K;->s()V

    if-eqz v5, :cond_64

    const/4 v12, 0x1

    if-eq v5, v12, :cond_64

    const/4 v4, 0x2

    if-eq v5, v4, :cond_64

    const/4 v4, 0x3

    if-eq v5, v4, :cond_62

    const/4 v4, 0x4

    if-eq v5, v4, :cond_62

    const/4 v4, 0x5

    if-eq v5, v4, :cond_60

    const/4 v5, 0x7

    .line 221
    invoke-virtual {v3, v5}, LT/K;->i(I)I

    move-result v4

    const/4 v5, 0x0

    :goto_37
    if-ge v5, v4, :cond_68

    const/16 v15, 0x8

    .line 222
    invoke-virtual {v3, v15}, LT/K;->t(I)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_37

    :cond_60
    if-nez v33, :cond_61

    .line 223
    invoke-static {v3, v13}, LT/b;->q(LT/K;LT/d;)V

    goto :goto_3e

    :cond_61
    const/4 v4, 0x3

    .line 224
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v5

    const/4 v4, 0x0

    :goto_38
    const/16 v46, 0x2

    add-int/lit8 v12, v5, 0x2

    if-ge v4, v12, :cond_68

    .line 225
    invoke-static {v3, v13}, LT/b;->r(LT/K;LT/d;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_38

    :cond_62
    if-nez v33, :cond_63

    const/4 v4, 0x0

    const/4 v5, 0x3

    :goto_39
    if-ge v4, v5, :cond_68

    .line 226
    invoke-static {v3, v13}, LT/b;->q(LT/K;LT/d;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_39

    :cond_63
    const/4 v4, 0x0

    :goto_3a
    const/4 v5, 0x3

    if-ge v4, v5, :cond_68

    .line 227
    invoke-static {v3, v13}, LT/b;->r(LT/K;LT/d;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_3a

    :cond_64
    if-nez v33, :cond_65

    const/4 v4, 0x0

    const/4 v5, 0x2

    :goto_3b
    if-ge v4, v5, :cond_68

    .line 228
    invoke-static {v3, v13}, LT/b;->q(LT/K;LT/d;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_3b

    :cond_65
    const/4 v4, 0x0

    :goto_3c
    const/4 v5, 0x2

    if-ge v4, v5, :cond_68

    .line 229
    invoke-static {v3, v13}, LT/b;->r(LT/K;LT/d;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_3c

    :cond_66
    :goto_3d
    if-nez v33, :cond_67

    .line 230
    invoke-static {v3, v13}, LT/b;->q(LT/K;LT/d;)V

    goto :goto_3e

    .line 231
    :cond_67
    invoke-static {v3, v13}, LT/b;->r(LT/K;LT/d;)V

    .line 232
    :cond_68
    :goto_3e
    invoke-virtual {v3}, LT/K;->s()V

    .line 233
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    :goto_3f
    const/4 v5, 0x7

    if-eqz v4, :cond_69

    .line 234
    invoke-virtual {v3, v5}, LT/K;->i(I)I

    move-result v4

    const/4 v12, 0x0

    :goto_40
    if-ge v12, v4, :cond_69

    const/16 v15, 0xf

    .line 235
    invoke-virtual {v3, v15}, LT/K;->t(I)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_40

    :cond_69
    if-lez v33, :cond_6e

    .line 236
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_6c

    .line 237
    invoke-virtual {v3}, LT/K;->b()I

    move-result v4

    const/16 v12, 0x42

    if-ge v4, v12, :cond_6a

    const/4 v4, 0x0

    goto :goto_41

    .line 238
    :cond_6a
    invoke-virtual {v3, v12}, LT/K;->t(I)V

    const/4 v4, 0x1

    :goto_41
    if-eqz v4, :cond_6b

    goto :goto_42

    .line 239
    :cond_6b
    const-string v0, "Can\'t parse bitrate DSI."

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 240
    :cond_6c
    :goto_42
    invoke-virtual {v3}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_6e

    .line 241
    invoke-virtual {v3}, LT/K;->c()V

    const/16 v15, 0x10

    .line 242
    invoke-virtual {v3, v15}, LT/K;->i(I)I

    move-result v4

    .line 243
    invoke-virtual {v3, v4}, LT/K;->u(I)V

    const/4 v4, 0x5

    .line 244
    invoke-virtual {v3, v4}, LT/K;->i(I)I

    move-result v12

    const/4 v4, 0x0

    :goto_43
    if-ge v4, v12, :cond_6d

    const/4 v5, 0x3

    .line 245
    invoke-virtual {v3, v5}, LT/K;->t(I)V

    const/16 v5, 0x8

    .line 246
    invoke-virtual {v3, v5}, LT/K;->t(I)V

    add-int/lit8 v4, v4, 0x1

    const/4 v5, 0x7

    goto :goto_43

    :cond_6d
    const/16 v5, 0x8

    goto :goto_44

    :cond_6e
    const/16 v5, 0x8

    const/16 v15, 0x10

    .line 247
    :goto_44
    invoke-virtual {v3}, LT/K;->c()V

    const/4 v12, 0x1

    if-ne v11, v12, :cond_70

    .line 248
    invoke-virtual {v3}, LT/K;->b()I

    move-result v4

    sub-int v4, v34, v4

    div-int/2addr v4, v5

    sub-int v4, v4, v28

    if-lt v8, v4, :cond_6f

    sub-int/2addr v8, v4

    .line 249
    invoke-virtual {v3, v8}, LT/K;->u(I)V

    goto :goto_45

    .line 250
    :cond_6f
    const-string v0, "pres_bytes is smaller than presentation bytes read."

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 251
    :cond_70
    :goto_45
    iget-boolean v3, v13, LT/d;->d:Z

    if-eqz v3, :cond_73

    iget v3, v13, LT/d;->a:I

    const/4 v4, -0x1

    if-eq v3, v4, :cond_71

    goto :goto_46

    .line 252
    :cond_71
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Can\'t determine channel mode of presentation "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_72
    move/from16 v45, v4

    move/from16 v37, v8

    move/from16 v50, v12

    const/16 v5, 0x8

    const/16 v15, 0x10

    .line 253
    :cond_73
    :goto_46
    iget-boolean v3, v13, LT/d;->d:Z

    if-eqz v3, :cond_7a

    .line 254
    iget v3, v13, LT/d;->a:I

    iget-boolean v4, v13, LT/d;->e:Z

    iget v8, v13, LT/d;->c:I

    packed-switch v3, :pswitch_data_0

    const/16 v10, 0xb

    const/16 v27, -0x1

    goto :goto_47

    :pswitch_0
    const/16 v10, 0xb

    const/16 v27, 0x18

    goto :goto_47

    :pswitch_1
    const/16 v10, 0xb

    const/16 v27, 0xe

    goto :goto_47

    :pswitch_2
    const/16 v10, 0xb

    const/16 v27, 0xd

    goto :goto_47

    :pswitch_3
    const/16 v10, 0xb

    const/16 v27, 0xc

    goto :goto_47

    :pswitch_4
    const/16 v10, 0xb

    const/16 v27, 0xb

    goto :goto_47

    :pswitch_5
    move/from16 v27, v5

    const/16 v10, 0xb

    goto :goto_47

    :pswitch_6
    const/16 v10, 0xb

    const/16 v27, 0x7

    goto :goto_47

    :pswitch_7
    const/16 v10, 0xb

    const/16 v27, 0x6

    goto :goto_47

    :pswitch_8
    const/16 v10, 0xb

    const/16 v27, 0x5

    goto :goto_47

    :pswitch_9
    const/16 v10, 0xb

    const/16 v27, 0x3

    goto :goto_47

    :pswitch_a
    const/16 v10, 0xb

    const/16 v27, 0x2

    goto :goto_47

    :pswitch_b
    const/16 v10, 0xb

    const/16 v27, 0x1

    :goto_47
    if-eq v3, v10, :cond_75

    const/16 v10, 0xc

    if-eq v3, v10, :cond_76

    const/16 v11, 0xd

    if-eq v3, v11, :cond_76

    const/16 v11, 0xe

    if-ne v3, v11, :cond_74

    goto :goto_48

    :cond_74
    const/4 v12, 0x1

    goto :goto_49

    :cond_75
    const/16 v10, 0xc

    :cond_76
    :goto_48
    if-nez v4, :cond_77

    add-int/lit8 v27, v27, -0x2

    :cond_77
    if-eqz v8, :cond_79

    const/4 v12, 0x1

    if-eq v8, v12, :cond_78

    goto :goto_49

    :cond_78
    add-int/lit8 v27, v27, -0x2

    goto :goto_49

    :cond_79
    const/4 v12, 0x1

    add-int/lit8 v27, v27, -0x4

    :goto_49
    move/from16 v3, v27

    goto :goto_4a

    :cond_7a
    const/16 v10, 0xc

    const/4 v12, 0x1

    .line 255
    iget v3, v13, LT/d;->b:I

    add-int/2addr v3, v12

    .line 256
    iget v4, v13, LT/d;->f:I

    const/4 v13, 0x4

    if-ne v4, v13, :cond_7c

    const/16 v4, 0x11

    if-ne v3, v4, :cond_7b

    move/from16 v27, v39

    goto :goto_49

    :cond_7b
    move/from16 v27, v3

    goto :goto_49

    :cond_7c
    :goto_4a
    if-lez v3, :cond_7d

    .line 257
    new-instance v4, Lo/m;

    invoke-direct {v4}, Lo/m;-><init>()V

    .line 258
    iput-object v1, v4, Lo/m;->a:Ljava/lang/String;

    .line 259
    invoke-static/range {v47 .. v47}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v4, Lo/m;->m:Ljava/lang/String;

    .line 260
    iput v3, v4, Lo/m;->B:I

    .line 261
    iput v6, v4, Lo/m;->C:I

    .line 262
    iput-object v2, v4, Lo/m;->q:Lo/k;

    .line 263
    iput-object v9, v4, Lo/m;->d:Ljava/lang/String;

    .line 264
    new-instance v1, Lo/n;

    invoke-direct {v1, v4}, Lo/n;-><init>(Lo/m;)V

    .line 265
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    move/from16 v42, v5

    move/from16 v4, v45

    move/from16 v12, v50

    const v6, 0x616c6163

    const/4 v13, 0x4

    const/16 v41, 0x3

    goto/16 :goto_20

    .line 266
    :cond_7d
    const-string v0, "Can\'t determine channel count of presentation."

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    .line 267
    :cond_7e
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unsupported AC-4 DSI version: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lo/D;->c(Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_7f
    move/from16 v45, v4

    move/from16 v37, v8

    move/from16 v50, v12

    move/from16 v35, v15

    const/16 v10, 0xc

    const/16 v15, 0x10

    const/16 v42, 0x8

    const v1, 0x646d6c70

    if-ne v3, v1, :cond_81

    if-lez v14, :cond_80

    move v4, v14

    move-object/from16 v10, v31

    move-object/from16 v6, v32

    move/from16 v11, v35

    move/from16 v8, v37

    const/4 v12, 0x2

    :goto_4b
    const/4 v15, 0x0

    const/16 v41, 0x3

    const/16 v46, 0x2

    goto/16 :goto_62

    .line 268
    :cond_80
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_81
    const v1, 0x64647473

    if-eq v3, v1, :cond_82

    const v1, 0x75647473

    if-ne v3, v1, :cond_83

    :cond_82
    const v6, 0x616c6163

    const/4 v13, 0x4

    const/16 v41, 0x3

    const/16 v46, 0x2

    goto/16 :goto_51

    :cond_83
    const v1, 0x644f7073

    if-ne v3, v1, :cond_84

    add-int/lit8 v1, v35, -0x8

    .line 269
    sget-object v3, Ln0/f;->a:[B

    array-length v4, v3

    add-int/2addr v4, v1

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v4

    add-int/lit8 v8, v37, 0x8

    .line 270
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    .line 271
    array-length v3, v3

    invoke-virtual {v0, v4, v3, v1}, Lr/o;->f([BII)V

    .line 272
    invoke-static {v4}, LT/b;->c([B)Ljava/util/ArrayList;

    move-result-object v11

    move-object/from16 v30, v11

    move-object/from16 v10, v31

    move-object/from16 v6, v32

    move/from16 v11, v35

    move/from16 v8, v37

    move/from16 v4, v45

    move/from16 v12, v50

    goto :goto_4b

    :cond_84
    const v1, 0x64664c61

    if-ne v3, v1, :cond_85

    add-int/lit8 v1, v35, -0xc

    add-int/lit8 v3, v35, -0x8

    .line 273
    new-array v3, v3, [B

    const/16 v4, 0x66

    const/16 v19, 0x0

    .line 274
    aput-byte v4, v3, v19

    const/16 v4, 0x4c

    const/16 v18, 0x1

    .line 275
    aput-byte v4, v3, v18

    const/16 v4, 0x61

    const/16 v46, 0x2

    .line 276
    aput-byte v4, v3, v46

    const/16 v4, 0x43

    const/16 v41, 0x3

    .line 277
    aput-byte v4, v3, v41

    add-int/lit8 v8, v37, 0xc

    .line 278
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    const/4 v13, 0x4

    .line 279
    invoke-virtual {v0, v3, v13, v1}, Lr/o;->f([BII)V

    .line 280
    invoke-static {v3}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v11

    :goto_4c
    move-object/from16 v30, v11

    move-object/from16 v10, v31

    move-object/from16 v6, v32

    move/from16 v11, v35

    move/from16 v8, v37

    move/from16 v4, v45

    move/from16 v12, v50

    :goto_4d
    const/4 v15, 0x0

    goto/16 :goto_62

    :cond_85
    const v6, 0x616c6163

    const/4 v13, 0x4

    const/16 v41, 0x3

    const/16 v46, 0x2

    if-ne v3, v6, :cond_86

    add-int/lit8 v1, v35, -0xc

    .line 281
    new-array v3, v1, [B

    add-int/lit8 v8, v37, 0xc

    .line 282
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    const/4 v4, 0x0

    .line 283
    invoke-virtual {v0, v3, v4, v1}, Lr/o;->f([BII)V

    .line 284
    sget-object v1, Lr/a;->a:[B

    .line 285
    new-instance v1, Lr/o;

    invoke-direct {v1, v3}, Lr/o;-><init>([B)V

    .line 286
    invoke-virtual {v1, v5}, Lr/o;->G(I)V

    .line 287
    invoke-virtual {v1}, Lr/o;->u()I

    move-result v4

    const/16 v5, 0x14

    .line 288
    invoke-virtual {v1, v5}, Lr/o;->G(I)V

    .line 289
    invoke-virtual {v1}, Lr/o;->y()I

    move-result v1

    .line 290
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v1, v4}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    .line 291
    iget-object v4, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    .line 292
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 293
    invoke-static {v3}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v11

    move v12, v1

    move-object/from16 v30, v11

    :goto_4e
    move-object/from16 v10, v31

    move-object/from16 v6, v32

    move/from16 v11, v35

    move/from16 v8, v37

    goto :goto_4d

    :cond_86
    const v1, 0x69616362

    if-ne v3, v1, :cond_8a

    add-int/lit8 v8, v37, 0x9

    .line 294
    invoke-virtual {v0, v8}, Lr/o;->G(I)V

    move-wide/from16 v3, v16

    const/4 v1, 0x0

    :goto_4f
    if-ge v1, v5, :cond_89

    .line 295
    iget v8, v0, Lr/o;->b:I

    iget v11, v0, Lr/o;->c:I

    if-eq v8, v11, :cond_88

    .line 296
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v8

    int-to-long v11, v8

    const-wide/16 v27, 0x7f

    and-long v27, v11, v27

    mul-int/lit8 v8, v1, 0x7

    shl-long v27, v27, v8

    or-long v3, v3, v27

    const-wide/16 v27, 0x80

    and-long v11, v11, v27

    cmp-long v8, v11, v16

    if-nez v8, :cond_87

    goto :goto_50

    :cond_87
    add-int/lit8 v1, v1, 0x1

    goto :goto_4f

    .line 297
    :cond_88
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Attempting to read a byte over the limit."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 298
    :cond_89
    :goto_50
    invoke-static {v3, v4}, La/a;->k(J)I

    move-result v1

    .line 299
    new-array v3, v1, [B

    const/4 v4, 0x0

    .line 300
    invoke-virtual {v0, v3, v4, v1}, Lr/o;->f([BII)V

    .line 301
    invoke-static {v3}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v11

    goto/16 :goto_4c

    :cond_8a
    move/from16 v4, v45

    move/from16 v12, v50

    goto :goto_4e

    .line 302
    :goto_51
    new-instance v1, Lo/m;

    invoke-direct {v1}, Lo/m;-><init>()V

    .line 303
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lo/m;->a:Ljava/lang/String;

    .line 304
    invoke-static/range {v29 .. v29}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lo/m;->m:Ljava/lang/String;

    move/from16 v12, v50

    .line 305
    iput v12, v1, Lo/m;->B:I

    move/from16 v4, v45

    .line 306
    iput v4, v1, Lo/m;->C:I

    .line 307
    iput-object v2, v1, Lo/m;->q:Lo/k;

    .line 308
    iput-object v9, v1, Lo/m;->d:Ljava/lang/String;

    .line 309
    new-instance v3, Lo/n;

    invoke-direct {v3, v1}, Lo/n;-><init>(Lo/m;)V

    .line 310
    iput-object v3, v7, Ln0/d;->d:Ljava/lang/Object;

    goto :goto_4e

    :cond_8b
    move-object/from16 v32, v5

    move-object/from16 v29, v6

    move/from16 v37, v8

    move-object/from16 v31, v10

    move-object/from16 v30, v11

    move/from16 v35, v15

    const v6, 0x616c6163

    const/16 v10, 0xc

    const/4 v13, 0x4

    const/16 v15, 0x10

    const/16 v41, 0x3

    const/16 v42, 0x8

    const/16 v46, 0x2

    const v1, 0x65736473

    :goto_52
    if-ne v3, v1, :cond_8c

    move-object/from16 v6, v32

    move/from16 v11, v35

    move/from16 v1, v37

    move v8, v1

    :goto_53
    const/4 v10, -0x1

    goto :goto_59

    .line 311
    :cond_8c
    iget v1, v0, Lr/o;->b:I

    move/from16 v8, v37

    if-lt v1, v8, :cond_8d

    const/4 v3, 0x1

    :goto_54
    const/4 v5, 0x0

    goto :goto_55

    :cond_8d
    const/4 v3, 0x0

    goto :goto_54

    .line 312
    :goto_55
    invoke-static {v5, v3}, LT/b;->e(Ljava/lang/String;Z)V

    :goto_56
    sub-int v3, v1, v8

    move/from16 v11, v35

    if-ge v3, v11, :cond_90

    .line 313
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 314
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v3

    if-lez v3, :cond_8e

    const/4 v5, 0x1

    :goto_57
    move-object/from16 v6, v32

    goto :goto_58

    :cond_8e
    const/4 v5, 0x0

    goto :goto_57

    .line 315
    :goto_58
    invoke-static {v6, v5}, LT/b;->e(Ljava/lang/String;Z)V

    .line 316
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v5

    const v10, 0x65736473

    if-ne v5, v10, :cond_8f

    goto :goto_53

    :cond_8f
    add-int/2addr v1, v3

    move-object/from16 v32, v6

    move/from16 v35, v11

    const/4 v5, 0x0

    const v6, 0x616c6163

    const/16 v10, 0xc

    goto :goto_56

    :cond_90
    move-object/from16 v6, v32

    const/4 v1, -0x1

    goto :goto_53

    :goto_59
    if-eq v1, v10, :cond_97

    .line 317
    invoke-static {v1, v0}, Ln0/f;->a(ILr/o;)LL/X;

    move-result-object v1

    .line 318
    iget-object v3, v1, LL/X;->l:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    .line 319
    iget-object v5, v1, LL/X;->m:Ljava/lang/Object;

    check-cast v5, [B

    if-eqz v5, :cond_96

    .line 320
    const-string v10, "audio/vorbis"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_94

    .line 321
    new-instance v10, Lr/o;

    invoke-direct {v10, v5}, Lr/o;-><init>([B)V

    const/4 v13, 0x1

    .line 322
    invoke-virtual {v10, v13}, Lr/o;->H(I)V

    const/4 v15, 0x0

    .line 323
    :goto_5a
    invoke-virtual {v10}, Lr/o;->a()I

    move-result v18

    if-lez v18, :cond_91

    invoke-virtual {v10}, Lr/o;->e()I

    move-result v13

    const/16 v0, 0xff

    if-ne v13, v0, :cond_91

    add-int/lit16 v15, v15, 0xff

    const/4 v13, 0x1

    .line 324
    invoke-virtual {v10, v13}, Lr/o;->H(I)V

    move-object/from16 v0, p0

    goto :goto_5a

    .line 325
    :cond_91
    invoke-virtual {v10}, Lr/o;->u()I

    move-result v0

    add-int/2addr v0, v15

    const/4 v13, 0x0

    .line 326
    :goto_5b
    invoke-virtual {v10}, Lr/o;->a()I

    move-result v15

    if-lez v15, :cond_93

    invoke-virtual {v10}, Lr/o;->e()I

    move-result v15

    move-object/from16 v23, v1

    const/16 v1, 0xff

    if-ne v15, v1, :cond_92

    add-int/lit16 v13, v13, 0xff

    const/4 v15, 0x1

    .line 327
    invoke-virtual {v10, v15}, Lr/o;->H(I)V

    move-object/from16 v1, v23

    goto :goto_5b

    :cond_92
    :goto_5c
    const/4 v15, 0x1

    goto :goto_5d

    :cond_93
    move-object/from16 v23, v1

    goto :goto_5c

    .line 328
    :goto_5d
    invoke-virtual {v10}, Lr/o;->u()I

    move-result v1

    add-int/2addr v1, v13

    .line 329
    new-array v13, v0, [B

    .line 330
    iget v10, v10, Lr/o;->b:I

    const/4 v15, 0x0

    .line 331
    invoke-static {v5, v10, v13, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v10, v0

    add-int/2addr v10, v1

    .line 332
    array-length v0, v5

    sub-int/2addr v0, v10

    .line 333
    new-array v1, v0, [B

    .line 334
    invoke-static {v5, v10, v1, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 335
    invoke-static {v13, v1}, LS0/I;->o(Ljava/lang/Object;Ljava/lang/Object;)LS0/Z;

    move-result-object v0

    :goto_5e
    move-object/from16 v10, v31

    goto :goto_61

    :cond_94
    move-object/from16 v23, v1

    const/4 v15, 0x0

    .line 336
    const-string v0, "audio/mp4a-latm"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_95

    .line 337
    new-instance v0, LT/K;

    .line 338
    array-length v1, v5

    invoke-direct {v0, v5, v1}, LT/K;-><init>([BI)V

    .line 339
    invoke-static {v0, v15}, LT/b;->p(LT/K;Z)LT/a;

    move-result-object v0

    .line 340
    iget v4, v0, LT/a;->b:I

    .line 341
    iget v12, v0, LT/a;->c:I

    .line 342
    iget-object v10, v0, LT/a;->a:Ljava/lang/String;

    goto :goto_5f

    :cond_95
    move-object/from16 v10, v31

    .line 343
    :goto_5f
    invoke-static {v5}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v0

    goto :goto_61

    :cond_96
    move-object/from16 v23, v1

    const/4 v15, 0x0

    :goto_60
    move-object/from16 v0, v30

    goto :goto_5e

    :cond_97
    const/4 v15, 0x0

    move-object/from16 v3, v29

    goto :goto_60

    :goto_61
    move-object/from16 v30, v0

    move-object/from16 v29, v3

    :goto_62
    add-int/2addr v8, v11

    move-object/from16 v0, p0

    move-object v5, v6

    move/from16 v3, v24

    move/from16 v13, v25

    move-object/from16 v1, v26

    move-object/from16 v6, v29

    move-object/from16 v11, v30

    goto/16 :goto_18

    :cond_98
    move/from16 v24, v3

    move-object/from16 v29, v6

    move-object/from16 v31, v10

    move-object/from16 v30, v11

    move/from16 v25, v13

    const/4 v15, 0x0

    .line 344
    iget-object v0, v7, Ln0/d;->d:Ljava/lang/Object;

    check-cast v0, Lo/n;

    if-nez v0, :cond_9a

    if-eqz v29, :cond_9a

    .line 345
    new-instance v0, Lo/m;

    invoke-direct {v0}, Lo/m;-><init>()V

    .line 346
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lo/m;->a:Ljava/lang/String;

    .line 347
    invoke-static/range {v29 .. v29}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lo/m;->m:Ljava/lang/String;

    move-object/from16 v10, v31

    .line 348
    iput-object v10, v0, Lo/m;->j:Ljava/lang/String;

    .line 349
    iput v12, v0, Lo/m;->B:I

    .line 350
    iput v4, v0, Lo/m;->C:I

    move/from16 v13, v25

    .line 351
    iput v13, v0, Lo/m;->D:I

    move-object/from16 v1, v30

    .line 352
    iput-object v1, v0, Lo/m;->p:Ljava/util/List;

    .line 353
    iput-object v2, v0, Lo/m;->q:Lo/k;

    .line 354
    iput-object v9, v0, Lo/m;->d:Ljava/lang/String;

    if-eqz v23, :cond_99

    move-object/from16 v1, v23

    .line 355
    iget-wide v2, v1, LL/X;->j:J

    .line 356
    invoke-static {v2, v3}, La/a;->O(J)I

    move-result v2

    .line 357
    iput v2, v0, Lo/m;->h:I

    .line 358
    iget-wide v1, v1, LL/X;->k:J

    .line 359
    invoke-static {v1, v2}, La/a;->O(J)I

    move-result v1

    .line 360
    iput v1, v0, Lo/m;->i:I

    .line 361
    :cond_99
    new-instance v1, Lo/n;

    invoke-direct {v1, v0}, Lo/n;-><init>(Lo/m;)V

    .line 362
    iput-object v1, v7, Ln0/d;->d:Ljava/lang/Object;

    :cond_9a
    :goto_63
    move-object/from16 v0, p0

    goto :goto_65

    :cond_9b
    move-object/from16 v20, v10

    move-object/from16 v21, v11

    move/from16 v22, v13

    move v15, v14

    move-object/from16 v0, p0

    move/from16 v5, p2

    move-object/from16 v6, p4

    move v1, v4

    goto/16 :goto_2

    .line 363
    :goto_64
    invoke-static/range {v0 .. v8}, Ln0/f;->h(Lr/o;IIIIILo/k;Ln0/d;I)V

    move/from16 v38, v2

    move/from16 v24, v3

    move/from16 v44, v8

    :goto_65
    add-int v2, v38, v24

    .line 364
    invoke-virtual {v0, v2}, Lr/o;->G(I)V

    add-int/lit8 v8, v44, 0x1

    move-object/from16 v6, p4

    move v14, v15

    move-object/from16 v10, v20

    move-object/from16 v11, v21

    move/from16 v13, v22

    const/16 v12, 0xc

    goto/16 :goto_0

    :cond_9c
    return-object v7

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(Ls/b;LT/w;JLo/k;ZZLR0/d;)Ljava/util/ArrayList;
    .locals 73

    move-object/from16 v0, p0

    .line 1
    iget-object v2, v0, Ls/b;->n:Ljava/util/ArrayList;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, 0x0

    .line 2
    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_58

    .line 3
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ls/b;

    .line 4
    iget v7, v6, Ls/d;->k:I

    const v8, 0x7472616b

    if-eq v7, v8, :cond_0

    move-object/from16 v43, v2

    move-object v0, v3

    move/from16 v44, v5

    :goto_1
    const/16 v33, 0x0

    goto/16 :goto_4b

    :cond_0
    const v7, 0x6d766864

    .line 5
    invoke-virtual {v0, v7}, Ls/b;->i(I)Ls/c;

    move-result-object v7

    .line 6
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v8, 0x6d646961

    .line 7
    invoke-virtual {v6, v8}, Ls/b;->h(I)Ls/b;

    move-result-object v9

    .line 8
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v10, 0x68646c72    # 4.3148E24f

    .line 9
    invoke-virtual {v9, v10}, Ls/b;->i(I)Ls/c;

    move-result-object v10

    .line 10
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    iget-object v10, v10, Ls/c;->l:Lr/o;

    const/16 v11, 0x10

    .line 12
    invoke-virtual {v10, v11}, Lr/o;->G(I)V

    .line 13
    invoke-virtual {v10}, Lr/o;->h()I

    move-result v10

    const v12, 0x736f756e

    const/4 v13, -0x1

    if-ne v10, v12, :cond_1

    const/4 v10, 0x1

    goto :goto_3

    :cond_1
    const v12, 0x76696465

    if-ne v10, v12, :cond_2

    const/4 v10, 0x2

    goto :goto_3

    :cond_2
    const v12, 0x74657874

    if-eq v10, v12, :cond_5

    const v12, 0x7362746c

    if-eq v10, v12, :cond_5

    const v12, 0x73756274

    if-eq v10, v12, :cond_5

    const v12, 0x636c6370

    if-ne v10, v12, :cond_3

    goto :goto_2

    :cond_3
    const v12, 0x6d657461

    if-ne v10, v12, :cond_4

    const/4 v10, 0x5

    goto :goto_3

    :cond_4
    move v10, v13

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v10, 0x3

    .line 14
    :goto_3
    const-string v12, ""

    const/4 v14, 0x4

    const-wide/16 v37, 0x0

    if-ne v10, v13, :cond_6

    move-object/from16 v43, v2

    move/from16 v44, v5

    const/4 v0, 0x0

    move-object/from16 v2, p7

    goto/16 :goto_1a

    :cond_6
    const v15, 0x746b6864

    .line 15
    invoke-virtual {v6, v15}, Ls/b;->i(I)Ls/c;

    move-result-object v15

    .line 16
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    iget-object v15, v15, Ls/c;->l:Lr/o;

    const/16 v4, 0x8

    .line 18
    invoke-virtual {v15, v4}, Lr/o;->G(I)V

    .line 19
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v16

    .line 20
    invoke-static/range {v16 .. v16}, Ln0/f;->c(I)I

    move-result v16

    if-nez v16, :cond_7

    goto :goto_4

    :cond_7
    move v4, v11

    .line 21
    :goto_4
    invoke-virtual {v15, v4}, Lr/o;->H(I)V

    .line 22
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v19

    .line 23
    invoke-virtual {v15, v14}, Lr/o;->H(I)V

    .line 24
    iget v4, v15, Lr/o;->b:I

    if-nez v16, :cond_8

    move v8, v14

    goto :goto_5

    :cond_8
    const/16 v8, 0x8

    :goto_5
    const/4 v14, 0x0

    :goto_6
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v14, v8, :cond_c

    .line 25
    iget-object v11, v15, Lr/o;->a:[B

    add-int v22, v4, v14

    .line 26
    aget-byte v11, v11, v22

    if-eq v11, v13, :cond_b

    if-nez v16, :cond_9

    .line 27
    invoke-virtual {v15}, Lr/o;->w()J

    move-result-wide v22

    goto :goto_7

    :cond_9
    invoke-virtual {v15}, Lr/o;->z()J

    move-result-wide v22

    :goto_7
    cmp-long v4, v22, v37

    if-nez v4, :cond_a

    :goto_8
    move-wide/from16 v22, v20

    :cond_a
    const/16 v4, 0x10

    goto :goto_9

    :cond_b
    add-int/lit8 v14, v14, 0x1

    const/16 v11, 0x10

    goto :goto_6

    .line 28
    :cond_c
    invoke-virtual {v15, v8}, Lr/o;->H(I)V

    goto :goto_8

    .line 29
    :goto_9
    invoke-virtual {v15, v4}, Lr/o;->H(I)V

    .line 30
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v8

    .line 31
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v11

    const/4 v14, 0x4

    .line 32
    invoke-virtual {v15, v14}, Lr/o;->H(I)V

    .line 33
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v14

    .line 34
    invoke-virtual {v15}, Lr/o;->h()I

    move-result v15

    const/high16 v4, -0x10000

    const/high16 v13, 0x10000

    if-nez v8, :cond_d

    if-ne v11, v13, :cond_d

    if-ne v14, v4, :cond_d

    if-nez v15, :cond_d

    const/16 v4, 0x5a

    :goto_a
    move-wide/from16 v13, v20

    move/from16 v20, v4

    goto :goto_b

    :cond_d
    if-nez v8, :cond_e

    if-ne v11, v4, :cond_e

    if-ne v14, v13, :cond_e

    if-nez v15, :cond_e

    const/16 v4, 0x10e

    goto :goto_a

    :cond_e
    if-ne v8, v4, :cond_f

    if-nez v11, :cond_f

    if-nez v14, :cond_f

    if-ne v15, v4, :cond_f

    const/16 v4, 0xb4

    goto :goto_a

    :cond_f
    move-wide/from16 v13, v20

    const/16 v20, 0x0

    :goto_b
    cmp-long v4, p2, v13

    if-nez v4, :cond_10

    move-wide/from16 v24, v22

    goto :goto_c

    :cond_10
    move-wide/from16 v24, p2

    .line 35
    :goto_c
    iget-object v4, v7, Ls/c;->l:Lr/o;

    invoke-static {v4}, Ln0/f;->d(Lr/o;)Ls/f;

    move-result-object v4

    iget-wide v7, v4, Ls/f;->l:J

    cmp-long v4, v24, v13

    if-nez v4, :cond_11

    move-wide/from16 v28, v7

    move-wide v7, v13

    :goto_d
    const v4, 0x6d696e66

    goto :goto_e

    .line 36
    :cond_11
    sget v4, Lr/w;->a:I

    .line 37
    sget-object v30, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v26, 0xf4240

    move-wide/from16 v28, v7

    invoke-static/range {v24 .. v30}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v7

    goto :goto_d

    .line 38
    :goto_e
    invoke-virtual {v9, v4}, Ls/b;->h(I)Ls/b;

    move-result-object v11

    .line 39
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v4, 0x7374626c

    .line 40
    invoke-virtual {v11, v4}, Ls/b;->h(I)Ls/b;

    move-result-object v11

    .line 41
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v4, 0x6d646864

    .line 42
    invoke-virtual {v9, v4}, Ls/b;->i(I)Ls/c;

    move-result-object v4

    .line 43
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    iget-object v4, v4, Ls/c;->l:Lr/o;

    const/16 v9, 0x8

    .line 45
    invoke-virtual {v4, v9}, Lr/o;->G(I)V

    .line 46
    invoke-virtual {v4}, Lr/o;->h()I

    move-result v9

    .line 47
    invoke-static {v9}, Ln0/f;->c(I)I

    move-result v9

    if-nez v9, :cond_12

    const/16 v15, 0x8

    goto :goto_f

    :cond_12
    const/16 v15, 0x10

    .line 48
    :goto_f
    invoke-virtual {v4, v15}, Lr/o;->H(I)V

    .line 49
    invoke-virtual {v4}, Lr/o;->w()J

    move-result-wide v25

    .line 50
    iget v15, v4, Lr/o;->b:I

    if-nez v9, :cond_13

    const/4 v13, 0x4

    goto :goto_10

    :cond_13
    const/16 v13, 0x8

    :goto_10
    const/4 v14, 0x0

    :goto_11
    if-ge v14, v13, :cond_17

    .line 51
    iget-object v0, v4, Lr/o;->a:[B

    add-int v16, v15, v14

    .line 52
    aget-byte v0, v0, v16

    move-object/from16 v43, v2

    const/4 v2, -0x1

    if-eq v0, v2, :cond_16

    if-nez v9, :cond_14

    .line 53
    invoke-virtual {v4}, Lr/o;->w()J

    move-result-wide v13

    goto :goto_12

    :cond_14
    invoke-virtual {v4}, Lr/o;->z()J

    move-result-wide v13

    :goto_12
    cmp-long v0, v13, v37

    if-nez v0, :cond_15

    :goto_13
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_14

    .line 54
    :cond_15
    sget v0, Lr/w;->a:I

    .line 55
    sget-object v27, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v23, 0xf4240

    move-wide/from16 v21, v13

    invoke-static/range {v21 .. v27}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v13

    goto :goto_14

    :cond_16
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v0, p0

    move-object/from16 v2, v43

    goto :goto_11

    :cond_17
    move-object/from16 v43, v2

    .line 56
    invoke-virtual {v4, v13}, Lr/o;->H(I)V

    goto :goto_13

    .line 57
    :goto_14
    invoke-virtual {v4}, Lr/o;->A()I

    move-result v0

    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    shr-int/lit8 v4, v0, 0xa

    and-int/lit8 v4, v4, 0x1f

    add-int/lit8 v4, v4, 0x60

    int-to-char v4, v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    shr-int/lit8 v4, v0, 0x5

    and-int/lit8 v4, v4, 0x1f

    add-int/lit8 v4, v4, 0x60

    int-to-char v4, v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v0, v0, 0x1f

    add-int/lit8 v0, v0, 0x60

    int-to-char v0, v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v21

    const v0, 0x73747364

    .line 59
    invoke-virtual {v11, v0}, Ls/b;->i(I)Ls/c;

    move-result-object v0

    if-eqz v0, :cond_57

    .line 60
    iget-object v0, v0, Ls/c;->l:Lr/o;

    move-object/from16 v22, p4

    move/from16 v23, p6

    move-object/from16 v18, v0

    .line 61
    invoke-static/range {v18 .. v23}, Ln0/f;->f(Lr/o;IILjava/lang/String;Lo/k;Z)Ln0/d;

    move-result-object v0

    if-nez p5, :cond_1d

    const v2, 0x65647473

    .line 62
    invoke-virtual {v6, v2}, Ls/b;->h(I)Ls/b;

    move-result-object v2

    if-eqz v2, :cond_1d

    const v4, 0x656c7374

    .line 63
    invoke-virtual {v2, v4}, Ls/b;->i(I)Ls/c;

    move-result-object v2

    if-nez v2, :cond_18

    move/from16 v44, v5

    const/4 v2, 0x0

    goto :goto_18

    .line 64
    :cond_18
    iget-object v2, v2, Ls/c;->l:Lr/o;

    const/16 v9, 0x8

    .line 65
    invoke-virtual {v2, v9}, Lr/o;->G(I)V

    .line 66
    invoke-virtual {v2}, Lr/o;->h()I

    move-result v4

    .line 67
    invoke-static {v4}, Ln0/f;->c(I)I

    move-result v4

    .line 68
    invoke-virtual {v2}, Lr/o;->y()I

    move-result v9

    .line 69
    new-array v11, v9, [J

    .line 70
    new-array v15, v9, [J

    move/from16 v44, v5

    const/4 v5, 0x0

    :goto_15
    if-ge v5, v9, :cond_1c

    move/from16 v16, v5

    const/4 v5, 0x1

    if-ne v4, v5, :cond_19

    .line 71
    invoke-virtual {v2}, Lr/o;->z()J

    move-result-wide v17

    goto :goto_16

    :cond_19
    invoke-virtual {v2}, Lr/o;->w()J

    move-result-wide v17

    :goto_16
    aput-wide v17, v11, v16

    if-ne v4, v5, :cond_1a

    .line 72
    invoke-virtual {v2}, Lr/o;->o()J

    move-result-wide v17

    move-wide/from16 v71, v17

    move/from16 v17, v4

    move-wide/from16 v4, v71

    goto :goto_17

    :cond_1a
    invoke-virtual {v2}, Lr/o;->h()I

    move-result v5

    move/from16 v17, v4

    int-to-long v4, v5

    :goto_17
    aput-wide v4, v15, v16

    .line 73
    invoke-virtual {v2}, Lr/o;->r()S

    move-result v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1b

    const/4 v4, 0x2

    .line 74
    invoke-virtual {v2, v4}, Lr/o;->H(I)V

    add-int/lit8 v5, v16, 0x1

    move/from16 v4, v17

    goto :goto_15

    .line 75
    :cond_1b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unsupported media rate."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 76
    :cond_1c
    invoke-static {v11, v15}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v2

    :goto_18
    if-eqz v2, :cond_1e

    .line 77
    iget-object v4, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v4, [J

    .line 78
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, [J

    move-object/from16 v32, v2

    move-object/from16 v31, v4

    goto :goto_19

    :cond_1d
    move/from16 v44, v5

    :cond_1e
    const/16 v31, 0x0

    const/16 v32, 0x0

    .line 79
    :goto_19
    iget-object v2, v0, Ln0/d;->d:Ljava/lang/Object;

    move-object/from16 v27, v2

    check-cast v27, Lo/n;

    if-nez v27, :cond_1f

    move-object/from16 v2, p7

    const/4 v0, 0x0

    goto :goto_1a

    .line 80
    :cond_1f
    new-instance v16, Ln0/r;

    .line 81
    iget v2, v0, Ln0/d;->b:I

    iget-object v4, v0, Ln0/d;->c:Ljava/lang/Object;

    check-cast v4, [Ln0/s;

    iget v0, v0, Ln0/d;->a:I

    move/from16 v30, v0

    move-wide/from16 v23, v7

    move/from16 v18, v10

    move/from16 v17, v19

    move-wide/from16 v19, v25

    move-wide/from16 v21, v28

    move/from16 v28, v2

    move-object/from16 v29, v4

    move-wide/from16 v25, v13

    invoke-direct/range {v16 .. v32}, Ln0/r;-><init>(IIJJJJLo/n;I[Ln0/s;I[J[J)V

    move-object/from16 v2, p7

    move-object/from16 v0, v16

    .line 82
    :goto_1a
    invoke-interface {v2, v0}, LR0/d;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Ln0/r;

    if-nez v14, :cond_20

    move-object v0, v3

    goto/16 :goto_1

    .line 83
    :cond_20
    iget-object v0, v14, Ln0/r;->g:Lo/n;

    const v4, 0x6d646961

    .line 84
    invoke-virtual {v6, v4}, Ls/b;->h(I)Ls/b;

    move-result-object v4

    .line 85
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x6d696e66

    .line 86
    invoke-virtual {v4, v5}, Ls/b;->h(I)Ls/b;

    move-result-object v4

    .line 87
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x7374626c

    .line 88
    invoke-virtual {v4, v5}, Ls/b;->h(I)Ls/b;

    move-result-object v4

    .line 89
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x7374737a

    .line 90
    invoke-virtual {v4, v5}, Ls/b;->i(I)Ls/c;

    move-result-object v5

    if-eqz v5, :cond_21

    .line 91
    new-instance v6, Ln0/e;

    invoke-direct {v6, v5, v0}, Ln0/e;-><init>(Ls/c;Lo/n;)V

    goto :goto_1b

    :cond_21
    const v5, 0x73747a32

    .line 92
    invoke-virtual {v4, v5}, Ls/b;->i(I)Ls/c;

    move-result-object v5

    if-eqz v5, :cond_56

    .line 93
    new-instance v6, LA0/f;

    invoke-direct {v6, v5}, LA0/f;-><init>(Ls/c;)V

    .line 94
    :goto_1b
    invoke-interface {v6}, Ln0/b;->b()I

    move-result v5

    if-nez v5, :cond_22

    .line 95
    new-instance v13, Ln0/u;

    const/4 v0, 0x0

    new-array v15, v0, [J

    new-array v4, v0, [I

    new-array v5, v0, [J

    new-array v6, v0, [I

    const-wide/16 v20, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v4

    move-object/from16 v18, v5

    move-object/from16 v19, v6

    invoke-direct/range {v13 .. v21}, Ln0/u;-><init>(Ln0/r;[J[II[J[IJ)V

    move-object v0, v3

    :goto_1c
    const/16 v33, 0x0

    goto/16 :goto_4a

    .line 96
    :cond_22
    iget v7, v14, Ln0/r;->b:I

    const/4 v8, 0x2

    if-ne v7, v8, :cond_23

    iget-wide v7, v14, Ln0/r;->f:J

    cmp-long v9, v7, v37

    if-lez v9, :cond_23

    int-to-float v9, v5

    long-to-float v7, v7

    const v8, 0x49742400    # 1000000.0f

    div-float/2addr v7, v8

    div-float/2addr v9, v7

    .line 97
    invoke-virtual {v0}, Lo/n;->a()Lo/m;

    move-result-object v0

    .line 98
    iput v9, v0, Lo/m;->v:F

    .line 99
    new-instance v7, Lo/n;

    invoke-direct {v7, v0}, Lo/n;-><init>(Lo/m;)V

    .line 100
    new-instance v15, Ln0/r;

    iget v0, v14, Ln0/r;->a:I

    iget v8, v14, Ln0/r;->b:I

    iget-wide v9, v14, Ln0/r;->c:J

    move-object v11, v6

    move-object/from16 v26, v7

    iget-wide v6, v14, Ln0/r;->d:J

    move-wide/from16 v20, v6

    iget-wide v6, v14, Ln0/r;->e:J

    move-wide/from16 v22, v6

    iget-wide v6, v14, Ln0/r;->f:J

    iget v13, v14, Ln0/r;->h:I

    move/from16 v16, v0

    iget-object v0, v14, Ln0/r;->l:[Ln0/s;

    move-object/from16 v28, v0

    iget v0, v14, Ln0/r;->k:I

    move/from16 v29, v0

    iget-object v0, v14, Ln0/r;->i:[J

    iget-object v14, v14, Ln0/r;->j:[J

    move-object/from16 v30, v0

    move-wide/from16 v24, v6

    move/from16 v17, v8

    move-wide/from16 v18, v9

    move/from16 v27, v13

    move-object/from16 v31, v14

    invoke-direct/range {v15 .. v31}, Ln0/r;-><init>(IIJJJJLo/n;I[Ln0/s;I[J[J)V

    move-object v14, v15

    goto :goto_1d

    :cond_23
    move-object v11, v6

    .line 101
    :goto_1d
    iget-wide v6, v14, Ln0/r;->c:J

    iget v0, v14, Ln0/r;->b:I

    iget-object v8, v14, Ln0/r;->j:[J

    iget-object v9, v14, Ln0/r;->g:Lo/n;

    iget-object v10, v14, Ln0/r;->i:[J

    const v13, 0x7374636f

    invoke-virtual {v4, v13}, Ls/b;->i(I)Ls/c;

    move-result-object v13

    if-nez v13, :cond_24

    const v13, 0x636f3634

    .line 102
    invoke-virtual {v4, v13}, Ls/b;->i(I)Ls/c;

    move-result-object v13

    .line 103
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v15, 0x1

    goto :goto_1e

    :cond_24
    const/4 v15, 0x0

    .line 104
    :goto_1e
    iget-object v13, v13, Ls/c;->l:Lr/o;

    const v2, 0x73747363

    .line 105
    invoke-virtual {v4, v2}, Ls/b;->i(I)Ls/c;

    move-result-object v2

    .line 106
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    iget-object v2, v2, Ls/c;->l:Lr/o;

    move-object/from16 v16, v8

    const v8, 0x73747473

    .line 108
    invoke-virtual {v4, v8}, Ls/b;->i(I)Ls/c;

    move-result-object v8

    .line 109
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    iget-object v8, v8, Ls/c;->l:Lr/o;

    move-object/from16 v17, v11

    const v11, 0x73747373

    .line 111
    invoke-virtual {v4, v11}, Ls/b;->i(I)Ls/c;

    move-result-object v11

    if-eqz v11, :cond_25

    .line 112
    iget-object v11, v11, Ls/c;->l:Lr/o;

    :goto_1f
    move-object/from16 v18, v12

    goto :goto_20

    :cond_25
    const/4 v11, 0x0

    goto :goto_1f

    :goto_20
    const v12, 0x63747473

    .line 113
    invoke-virtual {v4, v12}, Ls/b;->i(I)Ls/c;

    move-result-object v4

    if-eqz v4, :cond_26

    .line 114
    iget-object v4, v4, Ls/c;->l:Lr/o;

    goto :goto_21

    :cond_26
    const/4 v4, 0x0

    .line 115
    :goto_21
    new-instance v12, Ln0/a;

    invoke-direct {v12, v2, v13, v15}, Ln0/a;-><init>(Lr/o;Lr/o;Z)V

    const/16 v2, 0xc

    .line 116
    invoke-virtual {v8, v2}, Lr/o;->G(I)V

    .line 117
    invoke-virtual {v8}, Lr/o;->y()I

    move-result v13

    const/16 v39, 0x1

    add-int/lit8 v13, v13, -0x1

    .line 118
    invoke-virtual {v8}, Lr/o;->y()I

    move-result v15

    move-object/from16 v19, v8

    .line 119
    invoke-virtual/range {v19 .. v19}, Lr/o;->y()I

    move-result v8

    if-eqz v4, :cond_27

    .line 120
    invoke-virtual {v4, v2}, Lr/o;->G(I)V

    .line 121
    invoke-virtual {v4}, Lr/o;->y()I

    move-result v20

    goto :goto_22

    :cond_27
    const/16 v20, 0x0

    :goto_22
    if-eqz v11, :cond_29

    .line 122
    invoke-virtual {v11, v2}, Lr/o;->G(I)V

    .line 123
    invoke-virtual {v11}, Lr/o;->y()I

    move-result v2

    if-lez v2, :cond_28

    .line 124
    invoke-virtual {v11}, Lr/o;->y()I

    move-result v21

    const/16 v39, 0x1

    add-int/lit8 v21, v21, -0x1

    move/from16 v22, v21

    move/from16 v21, v2

    goto :goto_24

    :cond_28
    move/from16 v21, v2

    const/4 v11, 0x0

    :goto_23
    const/16 v22, -0x1

    goto :goto_24

    :cond_29
    const/16 v21, 0x0

    goto :goto_23

    .line 125
    :goto_24
    invoke-interface/range {v17 .. v17}, Ln0/b;->a()I

    move-result v2

    move-object/from16 v23, v4

    .line 126
    iget-object v4, v9, Lo/n;->n:Ljava/lang/String;

    move-object/from16 v24, v11

    iget v11, v9, Lo/n;->D:I

    move-object/from16 v25, v9

    const/4 v9, -0x1

    if-eq v2, v9, :cond_2a

    .line 127
    const-string v9, "audio/raw"

    .line 128
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2b

    const-string v9, "audio/g711-mlaw"

    .line 129
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2b

    const-string v9, "audio/g711-alaw"

    .line 130
    invoke-virtual {v9, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2a

    goto :goto_25

    :cond_2a
    move-object/from16 v26, v3

    goto/16 :goto_2a

    :cond_2b
    :goto_25
    if-nez v13, :cond_2a

    if-nez v20, :cond_2a

    if-nez v21, :cond_2a

    .line 131
    iget v4, v12, Ln0/a;->a:I

    new-array v9, v4, [J

    .line 132
    new-array v13, v4, [I

    .line 133
    :goto_26
    invoke-virtual {v12}, Ln0/a;->a()Z

    move-result v15

    if-eqz v15, :cond_2c

    .line 134
    iget v15, v12, Ln0/a;->b:I

    move/from16 v27, v2

    move-object/from16 v26, v3

    iget-wide v2, v12, Ln0/a;->d:J

    aput-wide v2, v9, v15

    .line 135
    iget v2, v12, Ln0/a;->c:I

    aput v2, v13, v15

    move-object/from16 v3, v26

    move/from16 v2, v27

    goto :goto_26

    :cond_2c
    move/from16 v27, v2

    move-object/from16 v26, v3

    int-to-long v2, v8

    const/16 v8, 0x2000

    .line 136
    div-int v8, v8, v27

    const/4 v12, 0x0

    const/4 v15, 0x0

    :goto_27
    if-ge v12, v4, :cond_2d

    move-wide/from16 v17, v2

    .line 137
    aget v2, v13, v12

    .line 138
    invoke-static {v2, v8}, Lr/w;->f(II)I

    move-result v2

    add-int/2addr v15, v2

    add-int/lit8 v12, v12, 0x1

    move-wide/from16 v2, v17

    goto :goto_27

    :cond_2d
    move-wide/from16 v17, v2

    .line 139
    new-array v2, v15, [J

    .line 140
    new-array v3, v15, [I

    .line 141
    new-array v12, v15, [J

    .line 142
    new-array v15, v15, [I

    move-object/from16 v19, v2

    move-object/from16 v20, v3

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    :goto_28
    if-ge v2, v4, :cond_2f

    .line 143
    aget v23, v13, v2

    .line 144
    aget-wide v28, v9, v2

    move/from16 v71, v22

    move/from16 v22, v2

    move/from16 v2, v21

    move/from16 v21, v71

    move/from16 v71, v23

    move/from16 v23, v4

    move/from16 v4, v71

    :goto_29
    if-lez v4, :cond_2e

    .line 145
    invoke-static {v8, v4}, Ljava/lang/Math;->min(II)I

    move-result v24

    .line 146
    aput-wide v28, v19, v21

    move/from16 v30, v4

    mul-int v4, v27, v24

    .line 147
    aput v4, v20, v21

    .line 148
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    move-result v2

    move/from16 v31, v8

    move-object v4, v9

    int-to-long v8, v3

    mul-long v8, v8, v17

    .line 149
    aput-wide v8, v12, v21

    const/16 v39, 0x1

    .line 150
    aput v39, v15, v21

    .line 151
    aget v8, v20, v21

    int-to-long v8, v8

    add-long v28, v28, v8

    add-int v3, v3, v24

    sub-int v8, v30, v24

    add-int/lit8 v21, v21, 0x1

    move-object v9, v4

    move v4, v8

    move/from16 v8, v31

    goto :goto_29

    :cond_2e
    move/from16 v31, v8

    move-object v4, v9

    add-int/lit8 v8, v22, 0x1

    move/from16 v22, v21

    move/from16 v4, v23

    move/from16 v21, v2

    move v2, v8

    move/from16 v8, v31

    goto :goto_28

    :cond_2f
    int-to-long v2, v3

    mul-long v2, v2, v17

    move/from16 v22, v0

    move-wide/from16 v45, v2

    move-wide/from16 v29, v6

    move-object/from16 v27, v10

    move-object/from16 v18, v19

    move-object/from16 v19, v20

    move/from16 v20, v21

    move/from16 v21, v11

    goto/16 :goto_37

    .line 152
    :goto_2a
    new-array v2, v5, [J

    .line 153
    new-array v3, v5, [I

    .line 154
    new-array v4, v5, [J

    .line 155
    new-array v9, v5, [I

    move/from16 v1, v21

    move/from16 v21, v11

    move v11, v1

    move-wide/from16 v29, v6

    move-object/from16 v27, v10

    move v1, v15

    move-wide/from16 v31, v37

    move-wide/from16 v40, v31

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/16 v28, 0x0

    const/16 v34, 0x0

    move v15, v13

    move v13, v8

    move/from16 v8, v22

    move/from16 v22, v0

    const/4 v0, 0x0

    .line 156
    :goto_2b
    const-string v6, "BoxParsers"

    if-ge v0, v5, :cond_38

    const/16 v36, 0x1

    :goto_2c
    if-nez v28, :cond_30

    .line 157
    invoke-virtual {v12}, Ln0/a;->a()Z

    move-result v36

    if-eqz v36, :cond_30

    move-object/from16 v42, v14

    move/from16 v45, v15

    .line 158
    iget-wide v14, v12, Ln0/a;->d:J

    move/from16 v46, v5

    .line 159
    iget v5, v12, Ln0/a;->c:I

    move/from16 v28, v5

    move-wide/from16 v40, v14

    move-object/from16 v14, v42

    move/from16 v15, v45

    move/from16 v5, v46

    goto :goto_2c

    :cond_30
    move/from16 v46, v5

    move-object/from16 v42, v14

    move/from16 v45, v15

    if-nez v36, :cond_31

    .line 160
    const-string v5, "Unexpected end of chunk data"

    invoke-static {v6, v5}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 161
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v2

    .line 162
    invoke-static {v3, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v3

    .line 163
    invoke-static {v4, v0}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v4

    .line 164
    invoke-static {v9, v0}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v5

    move-object v15, v5

    move v5, v0

    :goto_2d
    move-object v12, v4

    move/from16 v0, v28

    goto/16 :goto_31

    :cond_31
    if-eqz v23, :cond_33

    move/from16 v6, v34

    :goto_2e
    if-nez v6, :cond_32

    if-lez v20, :cond_32

    .line 165
    invoke-virtual/range {v23 .. v23}, Lr/o;->y()I

    move-result v6

    .line 166
    invoke-virtual/range {v23 .. v23}, Lr/o;->h()I

    move-result v10

    add-int/lit8 v20, v20, -0x1

    goto :goto_2e

    :cond_32
    add-int/lit8 v6, v6, -0x1

    move/from16 v34, v6

    .line 167
    :cond_33
    aput-wide v40, v2, v0

    .line 168
    invoke-interface/range {v17 .. v17}, Ln0/b;->c()I

    move-result v5

    aput v5, v3, v0

    if-le v5, v7, :cond_34

    move v7, v5

    :cond_34
    int-to-long v5, v10

    add-long v5, v31, v5

    .line 169
    aput-wide v5, v4, v0

    if-nez v24, :cond_35

    const/4 v5, 0x1

    goto :goto_2f

    :cond_35
    const/4 v5, 0x0

    .line 170
    :goto_2f
    aput v5, v9, v0

    if-ne v0, v8, :cond_36

    const/16 v39, 0x1

    .line 171
    aput v39, v9, v0

    add-int/lit8 v11, v11, -0x1

    if-lez v11, :cond_36

    .line 172
    invoke-virtual/range {v24 .. v24}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 173
    invoke-virtual/range {v24 .. v24}, Lr/o;->y()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    move v8, v5

    :cond_36
    int-to-long v5, v13

    add-long v31, v31, v5

    add-int/lit8 v1, v1, -0x1

    if-nez v1, :cond_37

    if-lez v45, :cond_37

    .line 174
    invoke-virtual/range {v19 .. v19}, Lr/o;->y()I

    move-result v1

    .line 175
    invoke-virtual/range {v19 .. v19}, Lr/o;->h()I

    move-result v5

    add-int/lit8 v15, v45, -0x1

    move v13, v5

    goto :goto_30

    :cond_37
    move/from16 v15, v45

    .line 176
    :goto_30
    aget v5, v3, v0

    int-to-long v5, v5

    add-long v40, v40, v5

    add-int/lit8 v28, v28, -0x1

    add-int/lit8 v0, v0, 0x1

    move-object/from16 v14, v42

    move/from16 v5, v46

    goto/16 :goto_2b

    :cond_38
    move/from16 v46, v5

    move-object/from16 v42, v14

    move/from16 v45, v15

    move-object v15, v9

    goto :goto_2d

    :goto_31
    int-to-long v8, v10

    add-long v8, v31, v8

    if-eqz v23, :cond_3a

    :goto_32
    if-lez v20, :cond_3a

    .line 177
    invoke-virtual/range {v23 .. v23}, Lr/o;->y()I

    move-result v4

    if-eqz v4, :cond_39

    const/4 v4, 0x0

    goto :goto_33

    .line 178
    :cond_39
    invoke-virtual/range {v23 .. v23}, Lr/o;->h()I

    add-int/lit8 v20, v20, -0x1

    goto :goto_32

    :cond_3a
    const/4 v4, 0x1

    :goto_33
    if-nez v11, :cond_3c

    if-nez v1, :cond_3c

    if-nez v0, :cond_3c

    if-nez v45, :cond_3c

    if-nez v34, :cond_3c

    if-nez v4, :cond_3b

    goto :goto_34

    :cond_3b
    move-object/from16 v14, v42

    goto :goto_36

    .line 179
    :cond_3c
    :goto_34
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v13, "Inconsistent stbl box for track "

    invoke-direct {v10, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v14, v42

    iget v13, v14, Ln0/r;->a:I

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, ": remainingSynchronizationSamples "

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, ", remainingSamplesAtTimestampDelta "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", remainingSamplesInChunk "

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingTimestampDeltaChanges "

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v13, v45

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingSamplesAtTimestampOffset "

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v0, v34

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v4, :cond_3d

    .line 180
    const-string v0, ", ctts invalid"

    goto :goto_35

    :cond_3d
    move-object/from16 v0, v18

    :goto_35
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 181
    invoke-static {v6, v0}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_36
    move-object/from16 v18, v2

    move-object/from16 v19, v3

    move/from16 v20, v7

    move-wide/from16 v45, v8

    .line 182
    :goto_37
    iget-wide v0, v14, Ln0/r;->c:J

    .line 183
    sget-object v53, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v47, 0xf4240

    move-wide/from16 v49, v0

    move-object/from16 v51, v53

    invoke-static/range {v45 .. v51}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v23

    if-nez v27, :cond_3e

    move-wide/from16 v0, v29

    .line 184
    invoke-static {v12, v0, v1}, Lr/w;->Q([JJ)V

    .line 185
    new-instance v16, Ln0/u;

    move-object/from16 v21, v12

    move-object/from16 v17, v14

    move-object/from16 v22, v15

    invoke-direct/range {v16 .. v24}, Ln0/u;-><init>(Ln0/r;[J[II[J[IJ)V

    :goto_38
    move-object/from16 v13, v16

    move-object/from16 v0, v26

    goto/16 :goto_1c

    :cond_3e
    move/from16 v3, v22

    move-object/from16 v2, v27

    move-wide/from16 v0, v29

    move-object/from16 v22, v15

    .line 186
    array-length v4, v2

    const/4 v6, 0x1

    if-ne v4, v6, :cond_40

    if-ne v3, v6, :cond_40

    array-length v4, v12

    const/4 v8, 0x2

    if-lt v4, v8, :cond_40

    .line 187
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    .line 188
    aget-wide v7, v16, v4

    .line 189
    aget-wide v47, v2, v4

    iget-wide v9, v14, Ln0/r;->c:J

    move/from16 v39, v6

    move-wide/from16 v23, v7

    iget-wide v6, v14, Ln0/r;->d:J

    move-wide/from16 v51, v6

    move-wide/from16 v49, v9

    .line 190
    invoke-static/range {v47 .. v53}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v6

    add-long v7, v23, v6

    .line 191
    array-length v6, v12

    add-int/lit8 v6, v6, -0x1

    const/4 v9, 0x4

    .line 192
    invoke-static {v9, v4, v6}, Lr/w;->i(III)I

    move-result v10

    .line 193
    array-length v11, v12

    sub-int/2addr v11, v9

    .line 194
    invoke-static {v11, v4, v6}, Lr/w;->i(III)I

    move-result v6

    .line 195
    aget-wide v27, v12, v4

    cmp-long v4, v27, v23

    if-gtz v4, :cond_3f

    aget-wide v9, v12, v10

    cmp-long v4, v23, v9

    if-gez v4, :cond_3f

    aget-wide v9, v12, v6

    cmp-long v4, v9, v7

    if-gez v4, :cond_3f

    cmp-long v4, v7, v45

    if-gtz v4, :cond_3f

    const/4 v4, 0x1

    goto :goto_39

    :cond_3f
    const/4 v4, 0x0

    :goto_39
    if-eqz v4, :cond_40

    sub-long v6, v45, v7

    sub-long v47, v23, v27

    move/from16 v4, v21

    int-to-long v8, v4

    .line 196
    iget-wide v10, v14, Ln0/r;->c:J

    move-wide/from16 v49, v8

    move-wide/from16 v51, v10

    .line 197
    invoke-static/range {v47 .. v53}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v8

    .line 198
    iget-wide v10, v14, Ln0/r;->c:J

    move-wide/from16 v47, v6

    move-wide/from16 v51, v10

    .line 199
    invoke-static/range {v47 .. v53}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v6

    cmp-long v4, v8, v37

    if-nez v4, :cond_41

    cmp-long v4, v6, v37

    if-eqz v4, :cond_40

    goto :goto_3a

    :cond_40
    move-object/from16 v4, p1

    goto :goto_3b

    :cond_41
    :goto_3a
    const-wide/32 v10, 0x7fffffff

    cmp-long v4, v8, v10

    if-gtz v4, :cond_40

    cmp-long v4, v6, v10

    if-gtz v4, :cond_40

    long-to-int v3, v8

    move-object/from16 v4, p1

    .line 200
    iput v3, v4, LT/w;->a:I

    long-to-int v3, v6

    .line 201
    iput v3, v4, LT/w;->b:I

    .line 202
    invoke-static {v12, v0, v1}, Lr/w;->Q([JJ)V

    const/16 v33, 0x0

    .line 203
    aget-wide v47, v2, v33

    const-wide/32 v49, 0xf4240

    iget-wide v0, v14, Ln0/r;->d:J

    move-wide/from16 v51, v0

    .line 204
    invoke-static/range {v47 .. v53}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v23

    .line 205
    new-instance v16, Ln0/u;

    move-object/from16 v21, v12

    move-object/from16 v17, v14

    invoke-direct/range {v16 .. v24}, Ln0/u;-><init>(Ln0/r;[J[II[J[IJ)V

    goto/16 :goto_38

    .line 206
    :goto_3b
    array-length v0, v2

    const/4 v6, 0x1

    const/16 v33, 0x0

    if-ne v0, v6, :cond_44

    aget-wide v0, v2, v33

    cmp-long v0, v0, v37

    if-nez v0, :cond_43

    .line 207
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    aget-wide v0, v16, v33

    move/from16 v2, v33

    .line 209
    :goto_3c
    array-length v3, v12

    if-ge v2, v3, :cond_42

    .line 210
    aget-wide v5, v12, v2

    sub-long v34, v5, v0

    iget-wide v5, v14, Ln0/r;->c:J

    .line 211
    sget-object v40, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v36, 0xf4240

    move-wide/from16 v38, v5

    invoke-static/range {v34 .. v40}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v5

    .line 212
    aput-wide v5, v12, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_3c

    :cond_42
    sub-long v5, v45, v0

    .line 213
    iget-wide v9, v14, Ln0/r;->c:J

    .line 214
    sget-object v11, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v7, 0xf4240

    invoke-static/range {v5 .. v11}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v23

    .line 215
    new-instance v16, Ln0/u;

    move-object/from16 v21, v12

    move-object/from16 v17, v14

    invoke-direct/range {v16 .. v24}, Ln0/u;-><init>(Ln0/r;[J[II[J[IJ)V

    move-object/from16 v13, v16

    move-object/from16 v0, v26

    goto/16 :goto_4a

    :cond_43
    const/4 v6, 0x1

    :cond_44
    move-object/from16 v0, v18

    move-object/from16 v1, v19

    move-object/from16 v15, v22

    if-ne v3, v6, :cond_45

    const/4 v6, 0x1

    goto :goto_3d

    :cond_45
    move/from16 v6, v33

    .line 216
    :goto_3d
    array-length v7, v2

    new-array v7, v7, [I

    .line 217
    array-length v8, v2

    new-array v8, v8, [I

    .line 218
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v9, v33

    move v10, v9

    move v11, v10

    move v13, v11

    .line 219
    :goto_3e
    array-length v4, v2

    if-ge v9, v4, :cond_4a

    move-object v4, v7

    move-object/from16 v17, v8

    .line 220
    aget-wide v7, v16, v9

    const-wide/16 v18, -0x1

    cmp-long v18, v7, v18

    if-eqz v18, :cond_49

    .line 221
    aget-wide v45, v2, v9

    move/from16 v18, v9

    move/from16 v19, v10

    iget-wide v9, v14, Ln0/r;->c:J

    move-wide/from16 v47, v9

    iget-wide v9, v14, Ln0/r;->d:J

    .line 222
    sget-object v51, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    move-wide/from16 v49, v9

    invoke-static/range {v45 .. v51}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v9

    move-object/from16 v21, v4

    const/4 v4, 0x1

    .line 223
    invoke-static {v12, v7, v8, v4}, Lr/w;->e([JJZ)I

    move-result v22

    aput v22, v21, v18

    .line 224
    :goto_3f
    aget v22, v21, v18

    if-ltz v22, :cond_46

    aget v23, v15, v22

    and-int/lit8 v23, v23, 0x1

    if-nez v23, :cond_46

    add-int/lit8 v22, v22, -0x1

    .line 225
    aput v22, v21, v18

    const/4 v4, 0x1

    goto :goto_3f

    :cond_46
    add-long/2addr v7, v9

    .line 226
    invoke-static {v12, v7, v8, v6}, Lr/w;->a([JJZ)I

    move-result v4

    aput v4, v17, v18

    const/4 v4, 0x2

    if-ne v3, v4, :cond_47

    .line 227
    :goto_40
    aget v9, v17, v18

    array-length v10, v12

    const/16 v39, 0x1

    add-int/lit8 v10, v10, -0x1

    if-ge v9, v10, :cond_47

    add-int/lit8 v9, v9, 0x1

    aget-wide v22, v12, v9

    cmp-long v10, v22, v7

    if-gtz v10, :cond_47

    .line 228
    aput v9, v17, v18

    goto :goto_40

    .line 229
    :cond_47
    aget v7, v17, v18

    aget v8, v21, v18

    sub-int v9, v7, v8

    add-int/2addr v9, v11

    if-eq v13, v8, :cond_48

    const/4 v8, 0x1

    goto :goto_41

    :cond_48
    move/from16 v8, v33

    :goto_41
    or-int v8, v19, v8

    move v13, v7

    move v10, v8

    move v11, v9

    goto :goto_42

    :cond_49
    move-object/from16 v21, v4

    move/from16 v18, v9

    move/from16 v19, v10

    const/4 v4, 0x2

    :goto_42
    add-int/lit8 v9, v18, 0x1

    move-object/from16 v8, v17

    move-object/from16 v7, v21

    goto :goto_3e

    :cond_4a
    move-object/from16 v21, v7

    move-object/from16 v17, v8

    move/from16 v19, v10

    if-eq v11, v5, :cond_4b

    const/4 v5, 0x1

    goto :goto_43

    :cond_4b
    move/from16 v5, v33

    :goto_43
    or-int v3, v19, v5

    if-eqz v3, :cond_4c

    .line 230
    new-array v4, v11, [J

    goto :goto_44

    :cond_4c
    move-object v4, v0

    :goto_44
    if-eqz v3, :cond_4d

    .line 231
    new-array v5, v11, [I

    goto :goto_45

    :cond_4d
    move-object v5, v1

    :goto_45
    if-eqz v3, :cond_4e

    move/from16 v20, v33

    :cond_4e
    if-eqz v3, :cond_4f

    .line 232
    new-array v6, v11, [I

    goto :goto_46

    :cond_4f
    move-object v6, v15

    .line 233
    :goto_46
    new-array v7, v11, [J

    move/from16 v49, v20

    move/from16 v8, v33

    move v9, v8

    move v10, v9

    move-wide/from16 v50, v37

    .line 234
    :goto_47
    array-length v11, v2

    if-ge v8, v11, :cond_54

    .line 235
    aget-wide v18, v16, v8

    .line 236
    aget v11, v21, v8

    .line 237
    aget v13, v17, v8

    move-object/from16 v27, v2

    if-eqz v3, :cond_50

    sub-int v2, v13, v11

    .line 238
    invoke-static {v0, v11, v4, v10, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 239
    invoke-static {v1, v11, v5, v10, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 240
    invoke-static {v15, v11, v6, v10, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_50
    move/from16 v2, v49

    :goto_48
    if-ge v11, v13, :cond_53

    move-object/from16 v20, v0

    move-object/from16 v22, v1

    .line 241
    iget-wide v0, v14, Ln0/r;->d:J

    .line 242
    sget-object v56, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v52, 0xf4240

    move-wide/from16 v54, v0

    invoke-static/range {v50 .. v56}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    .line 243
    aget-wide v23, v12, v11

    sub-long v52, v23, v18

    const-wide/32 v54, 0xf4240

    move-wide/from16 v23, v0

    iget-wide v0, v14, Ln0/r;->c:J

    move-object/from16 v58, v56

    move-wide/from16 v56, v0

    .line 244
    invoke-static/range {v52 .. v58}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v0

    cmp-long v28, v0, v37

    if-gez v28, :cond_51

    const/4 v9, 0x1

    :cond_51
    add-long v0, v23, v0

    .line 245
    aput-wide v0, v7, v10

    if-eqz v3, :cond_52

    .line 246
    aget v0, v5, v10

    if-le v0, v2, :cond_52

    .line 247
    aget v2, v22, v11

    :cond_52
    add-int/lit8 v10, v10, 0x1

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, v20

    move-object/from16 v1, v22

    goto :goto_48

    :cond_53
    move-object/from16 v20, v0

    move-object/from16 v22, v1

    .line 248
    aget-wide v0, v27, v8

    add-long v50, v50, v0

    add-int/lit8 v8, v8, 0x1

    move/from16 v49, v2

    move-object/from16 v0, v20

    move-object/from16 v1, v22

    move-object/from16 v2, v27

    goto :goto_47

    .line 249
    :cond_54
    iget-wide v0, v14, Ln0/r;->d:J

    .line 250
    sget-object v56, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    const-wide/32 v52, 0xf4240

    move-wide/from16 v54, v0

    invoke-static/range {v50 .. v56}, Lr/w;->R(JJJLjava/math/RoundingMode;)J

    move-result-wide v52

    if-eqz v9, :cond_55

    .line 251
    invoke-virtual/range {v25 .. v25}, Lo/n;->a()Lo/m;

    move-result-object v0

    const/4 v1, 0x1

    .line 252
    iput-boolean v1, v0, Lo/m;->s:Z

    .line 253
    new-instance v1, Lo/n;

    invoke-direct {v1, v0}, Lo/n;-><init>(Lo/m;)V

    .line 254
    new-instance v54, Ln0/r;

    iget v0, v14, Ln0/r;->a:I

    iget v2, v14, Ln0/r;->b:I

    iget-wide v8, v14, Ln0/r;->c:J

    iget-wide v10, v14, Ln0/r;->d:J

    iget-wide v12, v14, Ln0/r;->e:J

    move/from16 v55, v0

    move-object/from16 v65, v1

    iget-wide v0, v14, Ln0/r;->f:J

    iget v3, v14, Ln0/r;->h:I

    iget-object v15, v14, Ln0/r;->l:[Ln0/s;

    move-wide/from16 v63, v0

    iget v0, v14, Ln0/r;->k:I

    iget-object v1, v14, Ln0/r;->i:[J

    iget-object v14, v14, Ln0/r;->j:[J

    move/from16 v68, v0

    move-object/from16 v69, v1

    move/from16 v56, v2

    move/from16 v66, v3

    move-wide/from16 v57, v8

    move-wide/from16 v59, v10

    move-wide/from16 v61, v12

    move-object/from16 v70, v14

    move-object/from16 v67, v15

    invoke-direct/range {v54 .. v70}, Ln0/r;-><init>(IIJJJJLo/n;I[Ln0/s;I[J[J)V

    move-object/from16 v46, v54

    goto :goto_49

    :cond_55
    move-object/from16 v46, v14

    .line 255
    :goto_49
    new-instance v45, Ln0/u;

    move-object/from16 v47, v4

    move-object/from16 v48, v5

    move-object/from16 v51, v6

    move-object/from16 v50, v7

    invoke-direct/range {v45 .. v53}, Ln0/u;-><init>(Ln0/r;[J[II[J[IJ)V

    move-object/from16 v0, v26

    move-object/from16 v13, v45

    .line 256
    :goto_4a
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_4b
    add-int/lit8 v5, v44, 0x1

    move-object v3, v0

    move-object/from16 v2, v43

    move-object/from16 v0, p0

    goto/16 :goto_0

    .line 257
    :cond_56
    const-string v0, "Track has no sample table size information"

    const/4 v1, 0x0

    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_57
    const/4 v1, 0x0

    .line 258
    const-string v0, "Malformed sample table (stbl) missing sample description (stsd)"

    invoke-static {v1, v0}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    move-result-object v0

    throw v0

    :cond_58
    move-object v0, v3

    return-object v0
.end method

.method public static h(Lr/o;IIIIILo/k;Ln0/d;I)V
    .locals 49

    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    add-int/lit8 v5, v1, 0x10

    .line 1
    invoke-virtual {v0, v5}, Lr/o;->G(I)V

    const/16 v5, 0x10

    .line 2
    invoke-virtual {v0, v5}, Lr/o;->H(I)V

    .line 3
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v5

    .line 4
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v6

    const/16 v7, 0x32

    .line 5
    invoke-virtual {v0, v7}, Lr/o;->H(I)V

    .line 6
    iget v7, v0, Lr/o;->b:I

    const v8, 0x656e6376

    move/from16 v10, p1

    if-ne v10, v8, :cond_2

    .line 7
    invoke-static {v0, v1, v2}, Ln0/f;->e(Lr/o;II)Landroid/util/Pair;

    move-result-object v8

    if-eqz v8, :cond_1

    .line 8
    iget-object v10, v8, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-nez v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    .line 9
    :cond_0
    iget-object v11, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v11, Ln0/s;

    iget-object v11, v11, Ln0/s;->b:Ljava/lang/String;

    invoke-virtual {v3, v11}, Lo/k;->d(Ljava/lang/String;)Lo/k;

    move-result-object v3

    .line 10
    :goto_0
    iget-object v11, v4, Ln0/d;->c:Ljava/lang/Object;

    check-cast v11, [Ln0/s;

    iget-object v8, v8, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v8, Ln0/s;

    aput-object v8, v11, p8

    .line 11
    :cond_1
    invoke-virtual {v0, v7}, Lr/o;->G(I)V

    :cond_2
    const v8, 0x6d317620

    .line 12
    const-string v11, "video/3gpp"

    if-ne v10, v8, :cond_3

    .line 13
    const-string v8, "video/mpeg"

    goto :goto_1

    :cond_3
    const v8, 0x48323633

    if-ne v10, v8, :cond_4

    move-object v8, v11

    goto :goto_1

    :cond_4
    const/4 v8, 0x0

    :goto_1
    const/high16 v14, 0x3f800000    # 1.0f

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, -0x1

    const/16 v19, -0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v27, -0x1

    const/16 v28, -0x1

    const/16 v29, -0x1

    const/16 v30, 0x8

    const/16 v31, 0x8

    const/16 v32, 0x0

    const/16 v33, 0x0

    :goto_2
    sub-int v12, v7, v1

    if-ge v12, v2, :cond_5

    .line 14
    invoke-virtual {v0, v7}, Lr/o;->G(I)V

    .line 15
    iget v12, v0, Lr/o;->b:I

    .line 16
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v13

    if-nez v13, :cond_6

    .line 17
    iget v9, v0, Lr/o;->b:I

    sub-int/2addr v9, v1

    if-ne v9, v2, :cond_6

    :cond_5
    move-object/from16 v38, v3

    move-object/from16 v33, v15

    move/from16 v37, v18

    move/from16 v7, v27

    move/from16 v26, v28

    move/from16 v11, v29

    move/from16 v24, v30

    move/from16 v25, v31

    const/4 v2, 0x0

    move-object/from16 v30, v8

    goto/16 :goto_45

    :cond_6
    if-lez v13, :cond_7

    const/4 v9, 0x1

    goto :goto_3

    :cond_7
    const/4 v9, 0x0

    .line 18
    :goto_3
    const-string v1, "childAtomSize must be positive"

    invoke-static {v1, v9}, LT/b;->e(Ljava/lang/String;Z)V

    .line 19
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v9

    const v2, 0x61766343

    if-ne v9, v2, :cond_a

    if-nez v8, :cond_8

    const/4 v1, 0x1

    :goto_4
    const/4 v2, 0x0

    goto :goto_5

    :cond_8
    const/4 v1, 0x0

    goto :goto_4

    .line 20
    :goto_5
    invoke-static {v2, v1}, LT/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v12, v12, 0x8

    .line 21
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 22
    invoke-static {v0}, LT/e;->a(Lr/o;)LT/e;

    move-result-object v1

    .line 23
    iget-object v15, v1, LT/e;->a:Ljava/util/ArrayList;

    .line 24
    iget v2, v1, LT/e;->b:I

    iput v2, v4, Ln0/d;->a:I

    if-nez v21, :cond_9

    .line 25
    iget v14, v1, LT/e;->k:F

    .line 26
    :cond_9
    iget-object v2, v1, LT/e;->l:Ljava/lang/String;

    .line 27
    iget v8, v1, LT/e;->j:I

    .line 28
    iget v9, v1, LT/e;->g:I

    .line 29
    iget v12, v1, LT/e;->h:I

    move-object/from16 v16, v2

    .line 30
    iget v2, v1, LT/e;->i:I

    move/from16 v19, v2

    .line 31
    iget v2, v1, LT/e;->e:I

    .line 32
    iget v1, v1, LT/e;->f:I

    .line 33
    const-string v23, "video/avc"

    move/from16 v25, v1

    move/from16 v30, v2

    move-object/from16 v38, v3

    move/from16 v27, v7

    move v7, v9

    move/from16 v31, v10

    move-object/from16 v28, v11

    move/from16 v26, v12

    move/from16 v29, v19

    const/4 v2, 0x0

    const/4 v12, -0x1

    move/from16 v19, v8

    move-object/from16 v8, v23

    goto/16 :goto_44

    :cond_a
    const v2, 0x68766343

    move/from16 v24, v7

    const-string v7, "video/hevc"

    if-ne v9, v2, :cond_e

    if-nez v8, :cond_b

    const/4 v1, 0x1

    :goto_6
    const/4 v2, 0x0

    goto :goto_7

    :cond_b
    const/4 v1, 0x0

    goto :goto_6

    .line 34
    :goto_7
    invoke-static {v2, v1}, LT/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v12, v12, 0x8

    .line 35
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    const/4 v1, 0x0

    .line 36
    invoke-static {v0, v1, v2}, LT/x;->a(Lr/o;ZLL/T;)LT/x;

    move-result-object v8

    .line 37
    iget-object v15, v8, LT/x;->a:Ljava/util/List;

    .line 38
    iget v1, v8, LT/x;->b:I

    iput v1, v4, Ln0/d;->a:I

    if-nez v21, :cond_c

    .line 39
    iget v14, v8, LT/x;->i:F

    .line 40
    :cond_c
    iget v1, v8, LT/x;->j:I

    .line 41
    iget-object v2, v8, LT/x;->k:Ljava/lang/String;

    .line 42
    iget v9, v8, LT/x;->h:I

    const/4 v12, -0x1

    if-eq v9, v12, :cond_d

    move/from16 v18, v9

    .line 43
    :cond_d
    iget v9, v8, LT/x;->e:I

    .line 44
    iget v12, v8, LT/x;->f:I

    move/from16 v16, v1

    .line 45
    iget v1, v8, LT/x;->g:I

    move/from16 v19, v1

    .line 46
    iget v1, v8, LT/x;->c:I

    move/from16 v23, v1

    .line 47
    iget v1, v8, LT/x;->d:I

    .line 48
    iget-object v8, v8, LT/x;->l:LL/T;

    move/from16 v25, v1

    move-object/from16 v38, v3

    move-object/from16 v33, v8

    move/from16 v31, v10

    move-object/from16 v28, v11

    move/from16 v26, v12

    move/from16 v29, v19

    move/from16 v30, v23

    move/from16 v27, v24

    const/4 v12, -0x1

    move-object v8, v7

    move v7, v9

    move/from16 v19, v16

    move-object/from16 v16, v2

    const/4 v2, 0x0

    goto/16 :goto_44

    :cond_e
    const v2, 0x6c687643

    move-object/from16 v25, v11

    const/4 v11, 0x2

    if-ne v9, v2, :cond_1a

    .line 49
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "lhvC must follow hvcC atom"

    .line 50
    invoke-static {v2, v1}, LT/b;->e(Ljava/lang/String;Z)V

    move-object/from16 v2, v33

    if-eqz v2, :cond_f

    .line 51
    iget-object v1, v2, LL/T;->j:Ljava/lang/Object;

    check-cast v1, LS0/I;

    .line 52
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    if-lt v1, v11, :cond_f

    const/4 v1, 0x1

    goto :goto_8

    :cond_f
    const/4 v1, 0x0

    :goto_8
    const-string v7, "must have at least two layers"

    .line 53
    invoke-static {v7, v1}, LT/b;->e(Ljava/lang/String;Z)V

    add-int/lit8 v12, v12, 0x8

    .line 54
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 55
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x1

    .line 56
    invoke-static {v0, v1, v2}, LT/x;->a(Lr/o;ZLL/T;)LT/x;

    move-result-object v7

    .line 57
    iget v1, v4, Ln0/d;->a:I

    iget v8, v7, LT/x;->b:I

    if-ne v1, v8, :cond_10

    const/4 v1, 0x1

    goto :goto_9

    :cond_10
    const/4 v1, 0x0

    :goto_9
    const-string v8, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"

    invoke-static {v8, v1}, LT/b;->e(Ljava/lang/String;Z)V

    .line 58
    iget v1, v7, LT/x;->e:I

    const/4 v12, -0x1

    move/from16 v8, v27

    if-eq v1, v12, :cond_12

    if-ne v8, v1, :cond_11

    const/4 v1, 0x1

    goto :goto_a

    :cond_11
    const/4 v1, 0x0

    .line 59
    :goto_a
    const-string v9, "colorSpace must be the same for both views"

    invoke-static {v9, v1}, LT/b;->e(Ljava/lang/String;Z)V

    .line 60
    :cond_12
    iget v1, v7, LT/x;->f:I

    move/from16 v9, v28

    if-eq v1, v12, :cond_14

    if-ne v9, v1, :cond_13

    const/4 v1, 0x1

    goto :goto_b

    :cond_13
    const/4 v1, 0x0

    .line 61
    :goto_b
    const-string v11, "colorRange must be the same for both views"

    invoke-static {v11, v1}, LT/b;->e(Ljava/lang/String;Z)V

    .line 62
    :cond_14
    iget v1, v7, LT/x;->g:I

    move/from16 v11, v29

    if-eq v1, v12, :cond_16

    if-ne v11, v1, :cond_15

    const/4 v1, 0x1

    goto :goto_c

    :cond_15
    const/4 v1, 0x0

    .line 63
    :goto_c
    const-string v12, "colorTransfer must be the same for both views"

    invoke-static {v12, v1}, LT/b;->e(Ljava/lang/String;Z)V

    .line 64
    :cond_16
    iget v1, v7, LT/x;->c:I

    move/from16 v12, v30

    if-ne v12, v1, :cond_17

    const/4 v1, 0x1

    :goto_d
    move/from16 v16, v8

    goto :goto_e

    :cond_17
    const/4 v1, 0x0

    goto :goto_d

    :goto_e
    const-string v8, "bitdepthLuma must be the same for both views"

    invoke-static {v8, v1}, LT/b;->e(Ljava/lang/String;Z)V

    .line 65
    iget v1, v7, LT/x;->d:I

    move/from16 v8, v31

    if-ne v8, v1, :cond_18

    const/4 v1, 0x1

    :goto_f
    move/from16 v26, v8

    goto :goto_10

    :cond_18
    const/4 v1, 0x0

    goto :goto_f

    :goto_10
    const-string v8, "bitdepthChroma must be the same for both views"

    invoke-static {v8, v1}, LT/b;->e(Ljava/lang/String;Z)V

    if-eqz v15, :cond_19

    .line 66
    invoke-static {}, LS0/I;->i()LS0/F;

    move-result-object v1

    .line 67
    invoke-virtual {v1, v15}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 68
    iget-object v8, v7, LT/x;->a:Ljava/util/List;

    .line 69
    invoke-virtual {v1, v8}, LS0/C;->c(Ljava/lang/Iterable;)V

    .line 70
    invoke-virtual {v1}, LS0/F;->f()LS0/Z;

    move-result-object v15

    goto :goto_11

    .line 71
    :cond_19
    const-string v1, "initializationData must be already set from hvcC atom"

    const/4 v8, 0x0

    invoke-static {v1, v8}, LT/b;->e(Ljava/lang/String;Z)V

    .line 72
    :goto_11
    iget-object v1, v7, LT/x;->k:Ljava/lang/String;

    .line 73
    const-string v7, "video/mv-hevc"

    move-object/from16 v33, v2

    move-object/from16 v38, v3

    move-object v8, v7

    move/from16 v31, v10

    move/from16 v29, v11

    move/from16 v30, v12

    move/from16 v7, v16

    move/from16 v27, v24

    move-object/from16 v28, v25

    move/from16 v25, v26

    const/4 v2, 0x0

    const/4 v12, -0x1

    move-object/from16 v16, v1

    move/from16 v26, v9

    goto/16 :goto_44

    :cond_1a
    move/from16 v7, v27

    move/from16 v26, v28

    move/from16 v34, v29

    move-object/from16 v2, v33

    move/from16 v27, v24

    move-object/from16 v28, v25

    move/from16 v24, v30

    move/from16 v25, v31

    const/16 v33, 0x5

    const v11, 0x76657875

    if-ne v9, v11, :cond_2a

    add-int/lit8 v9, v12, 0x8

    .line 74
    invoke-virtual {v0, v9}, Lr/o;->G(I)V

    .line 75
    iget v9, v0, Lr/o;->b:I

    move-object/from16 v30, v8

    const/4 v11, 0x0

    :goto_12
    sub-int v8, v9, v12

    if-ge v8, v13, :cond_23

    .line 76
    invoke-virtual {v0, v9}, Lr/o;->G(I)V

    .line 77
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v8

    move/from16 v36, v9

    if-lez v8, :cond_1b

    const/4 v9, 0x1

    goto :goto_13

    :cond_1b
    const/4 v9, 0x0

    .line 78
    :goto_13
    invoke-static {v1, v9}, LT/b;->e(Ljava/lang/String;Z)V

    .line 79
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v9

    const v4, 0x65796573

    if-ne v9, v4, :cond_22

    add-int/lit8 v9, v36, 0x8

    .line 80
    invoke-virtual {v0, v9}, Lr/o;->G(I)V

    .line 81
    iget v4, v0, Lr/o;->b:I

    :goto_14
    sub-int v9, v4, v36

    if-ge v9, v8, :cond_21

    .line 82
    invoke-virtual {v0, v4}, Lr/o;->G(I)V

    .line 83
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v9

    if-lez v9, :cond_1c

    const/4 v11, 0x1

    goto :goto_15

    :cond_1c
    const/4 v11, 0x0

    .line 84
    :goto_15
    invoke-static {v1, v11}, LT/b;->e(Ljava/lang/String;Z)V

    .line 85
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v11

    move-object/from16 v37, v1

    const v1, 0x73747269

    if-ne v11, v1, :cond_20

    const/4 v1, 0x4

    .line 86
    invoke-virtual {v0, v1}, Lr/o;->H(I)V

    .line 87
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v1

    .line 88
    new-instance v4, Le1/b;

    new-instance v9, Ln0/c;

    and-int/lit8 v11, v1, 0x1

    move/from16 v38, v1

    const/4 v1, 0x1

    if-ne v11, v1, :cond_1d

    const/4 v1, 0x1

    goto :goto_16

    :cond_1d
    const/4 v1, 0x0

    :goto_16
    and-int/lit8 v11, v38, 0x2

    move/from16 v39, v8

    const/4 v8, 0x2

    if-ne v11, v8, :cond_1e

    const/4 v8, 0x1

    goto :goto_17

    :cond_1e
    const/4 v8, 0x0

    :goto_17
    and-int/lit8 v11, v38, 0x8

    move-object/from16 v38, v3

    const/16 v3, 0x8

    if-ne v11, v3, :cond_1f

    const/4 v3, 0x1

    goto :goto_18

    :cond_1f
    const/4 v3, 0x0

    .line 89
    :goto_18
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 90
    iput-boolean v1, v9, Ln0/c;->a:Z

    .line 91
    iput-boolean v8, v9, Ln0/c;->b:Z

    .line 92
    iput-boolean v3, v9, Ln0/c;->c:Z

    const/16 v1, 0x15

    .line 93
    invoke-direct {v4, v9, v1}, Le1/b;-><init>(Ljava/lang/Object;I)V

    goto :goto_19

    :cond_20
    move-object/from16 v38, v3

    move/from16 v39, v8

    add-int/2addr v4, v9

    move-object/from16 v1, v37

    goto :goto_14

    :cond_21
    move-object/from16 v37, v1

    move-object/from16 v38, v3

    move/from16 v39, v8

    const/4 v4, 0x0

    :goto_19
    move-object v11, v4

    goto :goto_1a

    :cond_22
    move-object/from16 v37, v1

    move-object/from16 v38, v3

    move/from16 v39, v8

    :goto_1a
    add-int v9, v36, v39

    move-object/from16 v4, p7

    move-object/from16 v1, v37

    move-object/from16 v3, v38

    goto/16 :goto_12

    :cond_23
    move-object/from16 v38, v3

    if-nez v11, :cond_24

    const/4 v1, 0x0

    goto :goto_1b

    .line 94
    :cond_24
    new-instance v1, Le1/b;

    const/16 v3, 0x16

    invoke-direct {v1, v11, v3}, Le1/b;-><init>(Ljava/lang/Object;I)V

    :goto_1b
    if-eqz v1, :cond_26

    .line 95
    iget-object v1, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v1, Le1/b;

    iget-object v1, v1, Le1/b;->k:Ljava/lang/Object;

    check-cast v1, Ln0/c;

    if-eqz v2, :cond_27

    .line 96
    iget-object v3, v2, LL/T;->j:Ljava/lang/Object;

    check-cast v3, LS0/I;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v3

    const/4 v8, 0x2

    if-lt v3, v8, :cond_27

    .line 97
    iget-boolean v3, v1, Ln0/c;->a:Z

    if-eqz v3, :cond_25

    .line 98
    iget-boolean v3, v1, Ln0/c;->b:Z

    if-eqz v3, :cond_25

    const/4 v3, 0x1

    goto :goto_1c

    :cond_25
    const/4 v3, 0x0

    .line 99
    :goto_1c
    const-string v4, "both eye views must be marked as available"

    .line 100
    invoke-static {v4, v3}, LT/b;->e(Ljava/lang/String;Z)V

    .line 101
    iget-boolean v1, v1, Ln0/c;->c:Z

    const/16 v23, 0x1

    xor-int/lit8 v1, v1, 0x1

    .line 102
    const-string v3, "for MV-HEVC, eye_views_reversed must be set to false"

    .line 103
    invoke-static {v3, v1}, LT/b;->e(Ljava/lang/String;Z)V

    :cond_26
    move/from16 v3, v18

    goto :goto_1d

    :cond_27
    move/from16 v3, v18

    const/4 v12, -0x1

    if-ne v3, v12, :cond_29

    .line 104
    iget-boolean v1, v1, Ln0/c;->c:Z

    if-eqz v1, :cond_28

    move/from16 v18, v33

    goto :goto_1e

    :cond_28
    const/16 v18, 0x4

    goto :goto_1e

    :cond_29
    :goto_1d
    move/from16 v18, v3

    :goto_1e
    move-object/from16 v33, v2

    :goto_1f
    move/from16 v31, v10

    move-object/from16 v8, v30

    move/from16 v29, v34

    const/4 v2, 0x0

    const/4 v12, -0x1

    move/from16 v30, v24

    goto/16 :goto_44

    :cond_2a
    move-object/from16 v38, v3

    move-object/from16 v30, v8

    move/from16 v3, v18

    const v1, 0x64766343

    if-eq v9, v1, :cond_2b

    const v1, 0x64767643

    if-ne v9, v1, :cond_2c

    :cond_2b
    move-object/from16 v18, v2

    move/from16 v37, v3

    move/from16 v31, v10

    move-object/from16 v33, v15

    move/from16 v11, v34

    const/4 v2, 0x0

    const/4 v12, -0x1

    goto/16 :goto_42

    :cond_2c
    const v1, 0x76706343

    const/16 v18, 0xa

    const/16 v4, 0xc

    const/16 v36, 0x7

    if-ne v9, v1, :cond_32

    if-nez v30, :cond_2d

    const/4 v1, 0x1

    :goto_20
    const/4 v7, 0x0

    goto :goto_21

    :cond_2d
    const/4 v1, 0x0

    goto :goto_20

    .line 105
    :goto_21
    invoke-static {v7, v1}, LT/b;->e(Ljava/lang/String;Z)V

    const v1, 0x76703038

    .line 106
    const-string v7, "video/x-vnd.on2.vp9"

    if-ne v10, v1, :cond_2e

    const-string v1, "video/x-vnd.on2.vp8"

    goto :goto_22

    :cond_2e
    move-object v1, v7

    :goto_22
    add-int/lit8 v12, v12, 0xc

    .line 107
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 108
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v9

    int-to-byte v9, v9

    .line 109
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v12

    int-to-byte v12, v12

    .line 110
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v24

    const/16 v37, 0x6

    shr-int/lit8 v8, v24, 0x4

    shr-int/lit8 v25, v24, 0x1

    const/16 v39, 0x3

    and-int/lit8 v11, v25, 0x7

    int-to-byte v11, v11

    .line 111
    invoke-virtual {v1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2f

    int-to-byte v7, v8

    .line 112
    sget-object v15, Lr/a;->a:[B

    .line 113
    new-array v4, v4, [B

    const/4 v15, 0x0

    const/16 v23, 0x1

    aput-byte v23, v4, v15

    aput-byte v23, v4, v23

    const/16 v29, 0x2

    aput-byte v9, v4, v29

    aput-byte v29, v4, v39

    const/16 v35, 0x4

    aput-byte v23, v4, v35

    aput-byte v12, v4, v33

    aput-byte v39, v4, v37

    aput-byte v23, v4, v36

    const/16 v9, 0x8

    aput-byte v7, v4, v9

    const/16 v7, 0x9

    aput-byte v35, v4, v7

    aput-byte v23, v4, v18

    const/16 v7, 0xb

    aput-byte v11, v4, v7

    invoke-static {v4}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v15

    :cond_2f
    and-int/lit8 v4, v24, 0x1

    if-eqz v4, :cond_30

    const/4 v4, 0x1

    goto :goto_23

    :cond_30
    const/4 v4, 0x0

    .line 114
    :goto_23
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v7

    .line 115
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v9

    .line 116
    invoke-static {v7}, Lo/f;->f(I)I

    move-result v7

    if-eqz v4, :cond_31

    const/16 v23, 0x1

    goto :goto_24

    :cond_31
    const/16 v23, 0x2

    .line 117
    :goto_24
    invoke-static {v9}, Lo/f;->g(I)I

    move-result v29

    move-object/from16 v33, v2

    move/from16 v18, v3

    move/from16 v25, v8

    move/from16 v30, v25

    move/from16 v31, v10

    move/from16 v26, v23

    const/4 v2, 0x0

    const/4 v12, -0x1

    move-object v8, v1

    goto/16 :goto_44

    :cond_32
    const/16 v37, 0x6

    const/16 v39, 0x3

    const v1, 0x61763143

    .line 118
    const-string v8, "BoxParsers"

    if-ne v9, v1, :cond_4c

    add-int/lit8 v1, v13, -0x8

    .line 119
    new-array v7, v1, [B

    const/4 v11, 0x0

    .line 120
    invoke-virtual {v0, v7, v11, v1}, Lr/o;->f([BII)V

    .line 121
    invoke-static {v7}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v15

    add-int/lit8 v12, v12, 0x8

    .line 122
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 123
    new-instance v1, LT/K;

    .line 124
    iget-object v7, v0, Lr/o;->a:[B

    .line 125
    array-length v9, v7

    invoke-direct {v1, v7, v9}, LT/K;-><init>([BI)V

    .line 126
    iget v7, v0, Lr/o;->b:I

    const/16 v9, 0x8

    mul-int/2addr v7, v9

    .line 127
    invoke-virtual {v1, v7}, LT/K;->q(I)V

    const/4 v7, 0x1

    .line 128
    invoke-virtual {v1, v7}, LT/K;->u(I)V

    move/from16 v7, v39

    .line 129
    invoke-virtual {v1, v7}, LT/K;->i(I)I

    move-result v9

    move/from16 v7, v37

    .line 130
    invoke-virtual {v1, v7}, LT/K;->t(I)V

    .line 131
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v7

    .line 132
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v12

    const/16 v41, -0x1

    const/4 v11, 0x2

    if-ne v9, v11, :cond_35

    if-eqz v7, :cond_35

    if-eqz v12, :cond_33

    move v7, v4

    goto :goto_25

    :cond_33
    move/from16 v7, v18

    :goto_25
    if-eqz v12, :cond_34

    move/from16 v18, v4

    :cond_34
    move/from16 v44, v7

    :goto_26
    move/from16 v45, v18

    goto :goto_29

    :cond_35
    if-gt v9, v11, :cond_38

    if-eqz v7, :cond_36

    move/from16 v9, v18

    goto :goto_27

    :cond_36
    const/16 v9, 0x8

    :goto_27
    if-eqz v7, :cond_37

    goto :goto_28

    :cond_37
    const/16 v18, 0x8

    :goto_28
    move/from16 v44, v9

    goto :goto_26

    :cond_38
    move/from16 v44, v41

    move/from16 v45, v44

    :goto_29
    const/16 v7, 0xd

    .line 133
    invoke-virtual {v1, v7}, LT/K;->t(I)V

    .line 134
    invoke-virtual {v1}, LT/K;->s()V

    const/4 v9, 0x4

    .line 135
    invoke-virtual {v1, v9}, LT/K;->i(I)I

    move-result v11

    const/16 v46, 0x0

    const/4 v9, 0x1

    if-eq v11, v9, :cond_39

    .line 136
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported obu_type: "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    :goto_2a
    move-object/from16 v1, v40

    const/16 v11, 0x8

    goto/16 :goto_31

    .line 138
    :cond_39
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v9

    if-eqz v9, :cond_3a

    .line 139
    const-string v1, "Unsupported obu_extension_flag"

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    goto :goto_2a

    .line 141
    :cond_3a
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v9

    .line 142
    invoke-virtual {v1}, LT/K;->s()V

    if-eqz v9, :cond_3b

    const/16 v9, 0x8

    .line 143
    invoke-virtual {v1, v9}, LT/K;->i(I)I

    move-result v11

    const/16 v9, 0x7f

    if-le v11, v9, :cond_3b

    .line 144
    const-string v1, "Excessive obu_size"

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    goto :goto_2a

    :cond_3b
    const/4 v9, 0x3

    .line 146
    invoke-virtual {v1, v9}, LT/K;->i(I)I

    move-result v11

    .line 147
    invoke-virtual {v1}, LT/K;->s()V

    .line 148
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v9

    if-eqz v9, :cond_3c

    .line 149
    const-string v1, "Unsupported reduced_still_picture_header"

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    goto :goto_2a

    .line 151
    :cond_3c
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v9

    if-eqz v9, :cond_3d

    .line 152
    const-string v1, "Unsupported timing_info_present_flag"

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    goto :goto_2a

    .line 154
    :cond_3d
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v9

    if-eqz v9, :cond_3e

    .line 155
    const-string v1, "Unsupported initial_display_delay_present_flag"

    invoke-static {v8, v1}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    new-instance v40, Lo/f;

    move/from16 v42, v41

    move/from16 v43, v41

    invoke-direct/range {v40 .. v46}, Lo/f;-><init>(IIIII[B)V

    goto/16 :goto_2a

    :cond_3e
    move/from16 v8, v33

    .line 157
    invoke-virtual {v1, v8}, LT/K;->i(I)I

    move-result v9

    const/4 v12, 0x0

    :goto_2b
    if-gt v12, v9, :cond_40

    .line 158
    invoke-virtual {v1, v4}, LT/K;->t(I)V

    .line 159
    invoke-virtual {v1, v8}, LT/K;->i(I)I

    move-result v4

    move/from16 v8, v36

    if-le v4, v8, :cond_3f

    .line 160
    invoke-virtual {v1}, LT/K;->s()V

    :cond_3f
    add-int/lit8 v12, v12, 0x1

    const/16 v4, 0xc

    const/4 v8, 0x5

    const/16 v36, 0x7

    goto :goto_2b

    :cond_40
    const/4 v4, 0x4

    .line 161
    invoke-virtual {v1, v4}, LT/K;->i(I)I

    move-result v8

    .line 162
    invoke-virtual {v1, v4}, LT/K;->i(I)I

    move-result v4

    const/16 v23, 0x1

    add-int/lit8 v8, v8, 0x1

    .line 163
    invoke-virtual {v1, v8}, LT/K;->t(I)V

    add-int/lit8 v4, v4, 0x1

    .line 164
    invoke-virtual {v1, v4}, LT/K;->t(I)V

    .line 165
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v4

    const/4 v8, 0x7

    if-eqz v4, :cond_41

    .line 166
    invoke-virtual {v1, v8}, LT/K;->t(I)V

    .line 167
    :cond_41
    invoke-virtual {v1, v8}, LT/K;->t(I)V

    .line 168
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_42

    const/4 v8, 0x2

    .line 169
    invoke-virtual {v1, v8}, LT/K;->t(I)V

    .line 170
    :cond_42
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v8

    if-eqz v8, :cond_43

    const/4 v8, 0x2

    const/4 v9, 0x1

    goto :goto_2c

    :cond_43
    const/4 v9, 0x1

    .line 171
    invoke-virtual {v1, v9}, LT/K;->i(I)I

    move-result v8

    :goto_2c
    if-lez v8, :cond_44

    .line 172
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v8

    if-nez v8, :cond_44

    .line 173
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    :cond_44
    const/4 v9, 0x3

    if-eqz v4, :cond_45

    .line 174
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    .line 175
    :cond_45
    invoke-virtual {v1, v9}, LT/K;->t(I)V

    .line 176
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v4

    const/4 v8, 0x2

    if-ne v11, v8, :cond_46

    if-eqz v4, :cond_46

    .line 177
    invoke-virtual {v1}, LT/K;->s()V

    :cond_46
    const/4 v9, 0x1

    if-eq v11, v9, :cond_47

    .line 178
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v4

    if-eqz v4, :cond_47

    const/4 v4, 0x1

    goto :goto_2d

    :cond_47
    const/4 v4, 0x0

    .line 179
    :goto_2d
    invoke-virtual {v1}, LT/K;->h()Z

    move-result v8

    const/16 v11, 0x8

    if-eqz v8, :cond_4b

    .line 180
    invoke-virtual {v1, v11}, LT/K;->i(I)I

    move-result v8

    .line 181
    invoke-virtual {v1, v11}, LT/K;->i(I)I

    move-result v9

    .line 182
    invoke-virtual {v1, v11}, LT/K;->i(I)I

    move-result v12

    if-nez v4, :cond_48

    const/4 v4, 0x1

    if-ne v8, v4, :cond_49

    if-ne v9, v7, :cond_49

    if-nez v12, :cond_49

    move v1, v4

    goto :goto_2e

    :cond_48
    const/4 v4, 0x1

    .line 183
    :cond_49
    invoke-virtual {v1, v4}, LT/K;->i(I)I

    move-result v23

    move/from16 v1, v23

    .line 184
    :goto_2e
    invoke-static {v8}, Lo/f;->f(I)I

    move-result v41

    if-ne v1, v4, :cond_4a

    const/16 v23, 0x1

    goto :goto_2f

    :cond_4a
    const/16 v23, 0x2

    .line 185
    :goto_2f
    invoke-static {v9}, Lo/f;->g(I)I

    move-result v1

    move/from16 v43, v41

    move/from16 v47, v45

    move/from16 v45, v1

    move/from16 v41, v23

    goto :goto_30

    :cond_4b
    move/from16 v43, v41

    move/from16 v47, v45

    move/from16 v45, v43

    .line 186
    :goto_30
    new-instance v42, Lo/f;

    move-object/from16 v48, v46

    move/from16 v46, v44

    move/from16 v44, v41

    invoke-direct/range {v42 .. v48}, Lo/f;-><init>(IIIII[B)V

    move-object/from16 v1, v42

    .line 187
    :goto_31
    const-string v4, "video/av01"

    iget v7, v1, Lo/f;->e:I

    iget v8, v1, Lo/f;->f:I

    iget v9, v1, Lo/f;->a:I

    iget v12, v1, Lo/f;->b:I

    iget v1, v1, Lo/f;->c:I

    move/from16 v29, v1

    move-object/from16 v33, v2

    move/from16 v18, v3

    move/from16 v30, v7

    move/from16 v25, v8

    move v7, v9

    move/from16 v31, v10

    move/from16 v26, v12

    const/4 v2, 0x0

    const/4 v12, -0x1

    move-object v8, v4

    goto/16 :goto_44

    :cond_4c
    const/16 v11, 0x8

    const v1, 0x636c6c69

    const/16 v4, 0x19

    if-ne v9, v1, :cond_4e

    if-nez v20, :cond_4d

    .line 188
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v20

    :cond_4d
    move-object/from16 v1, v20

    const/16 v4, 0x15

    .line 189
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 190
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v4

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 191
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v4

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v20, v1

    move-object/from16 v33, v2

    move/from16 v18, v3

    goto/16 :goto_1f

    :cond_4e
    const v1, 0x6d646376

    if-ne v9, v1, :cond_50

    if-nez v20, :cond_4f

    .line 192
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v20

    :cond_4f
    move-object/from16 v1, v20

    .line 193
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v4

    .line 194
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v8

    .line 195
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v9

    .line 196
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v12

    .line 197
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v11

    move-object/from16 v18, v2

    .line 198
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v2

    move/from16 v31, v10

    .line 199
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v10

    move-object/from16 v33, v15

    .line 200
    invoke-virtual {v0}, Lr/o;->r()S

    move-result v15

    .line 201
    invoke-virtual {v0}, Lr/o;->w()J

    move-result-wide v35

    .line 202
    invoke-virtual {v0}, Lr/o;->w()J

    move-result-wide v39

    move/from16 v37, v3

    const/4 v3, 0x1

    .line 203
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 204
    invoke-virtual {v1, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 205
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 206
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 207
    invoke-virtual {v1, v8}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 208
    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 209
    invoke-virtual {v1, v12}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 210
    invoke-virtual {v1, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 211
    invoke-virtual {v1, v15}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x2710

    .line 212
    div-long v8, v35, v2

    long-to-int v4, v8

    int-to-short v4, v4

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 213
    div-long v2, v39, v2

    long-to-int v2, v2

    int-to-short v2, v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v20, v1

    move-object/from16 v8, v30

    move-object/from16 v15, v33

    move/from16 v29, v34

    const/4 v2, 0x0

    :goto_32
    const/4 v12, -0x1

    :goto_33
    move-object/from16 v33, v18

    move/from16 v30, v24

    :goto_34
    move/from16 v18, v37

    goto/16 :goto_44

    :cond_50
    move-object/from16 v18, v2

    move/from16 v37, v3

    move/from16 v31, v10

    move-object/from16 v33, v15

    const v1, 0x64323633

    if-ne v9, v1, :cond_52

    if-nez v30, :cond_51

    const/4 v9, 0x1

    :goto_35
    const/4 v2, 0x0

    goto :goto_36

    :cond_51
    const/4 v9, 0x0

    goto :goto_35

    .line 214
    :goto_36
    invoke-static {v2, v9}, LT/b;->e(Ljava/lang/String;Z)V

    move/from16 v30, v24

    move-object/from16 v8, v28

    move-object/from16 v15, v33

    move/from16 v29, v34

    const/4 v12, -0x1

    :goto_37
    move-object/from16 v33, v18

    goto :goto_34

    :cond_52
    const/4 v2, 0x0

    const v1, 0x65736473

    if-ne v9, v1, :cond_55

    if-nez v30, :cond_53

    const/4 v9, 0x1

    goto :goto_38

    :cond_53
    const/4 v9, 0x0

    .line 215
    :goto_38
    invoke-static {v2, v9}, LT/b;->e(Ljava/lang/String;Z)V

    .line 216
    invoke-static {v12, v0}, Ln0/f;->a(ILr/o;)LL/X;

    move-result-object v1

    .line 217
    iget-object v3, v1, LL/X;->l:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    .line 218
    iget-object v4, v1, LL/X;->m:Ljava/lang/Object;

    check-cast v4, [B

    if-eqz v4, :cond_54

    .line 219
    invoke-static {v4}, LS0/I;->n(Ljava/lang/Object;)LS0/Z;

    move-result-object v15

    goto :goto_39

    :cond_54
    move-object/from16 v15, v33

    :goto_39
    move-object/from16 v32, v1

    move-object v8, v3

    move-object/from16 v33, v18

    move/from16 v30, v24

    move/from16 v29, v34

    move/from16 v18, v37

    const/4 v12, -0x1

    goto/16 :goto_44

    :cond_55
    const v1, 0x70617370

    if-ne v9, v1, :cond_56

    add-int/lit8 v12, v12, 0x8

    .line 220
    invoke-virtual {v0, v12}, Lr/o;->G(I)V

    .line 221
    invoke-virtual {v0}, Lr/o;->y()I

    move-result v1

    .line 222
    invoke-virtual {v0}, Lr/o;->y()I

    move-result v3

    int-to-float v1, v1

    int-to-float v3, v3

    div-float/2addr v1, v3

    move v14, v1

    move-object/from16 v8, v30

    move-object/from16 v15, v33

    move/from16 v29, v34

    const/4 v12, -0x1

    const/16 v21, 0x1

    goto :goto_33

    :cond_56
    const v1, 0x73763364

    if-ne v9, v1, :cond_59

    add-int/lit8 v1, v12, 0x8

    :goto_3a
    sub-int v3, v1, v12

    if-ge v3, v13, :cond_58

    .line 223
    invoke-virtual {v0, v1}, Lr/o;->G(I)V

    .line 224
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v3

    .line 225
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v4

    const v8, 0x70726f6a

    if-ne v4, v8, :cond_57

    .line 226
    iget-object v4, v0, Lr/o;->a:[B

    add-int/2addr v3, v1

    .line 227
    invoke-static {v4, v1, v3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v1

    move-object/from16 v17, v1

    goto :goto_3b

    :cond_57
    add-int/2addr v1, v3

    goto :goto_3a

    :cond_58
    move-object/from16 v17, v2

    :goto_3b
    move-object/from16 v8, v30

    move-object/from16 v15, v33

    move/from16 v29, v34

    goto/16 :goto_32

    :cond_59
    const v1, 0x73743364

    if-ne v9, v1, :cond_5f

    .line 228
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v1

    const/4 v9, 0x3

    .line 229
    invoke-virtual {v0, v9}, Lr/o;->H(I)V

    if-nez v1, :cond_5d

    .line 230
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v1

    if-eqz v1, :cond_5c

    const/4 v3, 0x1

    if-eq v1, v3, :cond_5b

    const/4 v8, 0x2

    if-eq v1, v8, :cond_5a

    if-eq v1, v9, :cond_5e

    goto :goto_3c

    :cond_5a
    const/4 v9, 0x2

    goto :goto_3d

    :cond_5b
    move v9, v3

    goto :goto_3d

    :cond_5c
    const/4 v9, 0x0

    goto :goto_3d

    :cond_5d
    :goto_3c
    move/from16 v9, v37

    :cond_5e
    :goto_3d
    move-object/from16 v8, v30

    move-object/from16 v15, v33

    move/from16 v29, v34

    const/4 v12, -0x1

    move-object/from16 v33, v18

    move/from16 v30, v24

    move/from16 v18, v9

    goto/16 :goto_44

    :cond_5f
    const/4 v3, 0x1

    const v1, 0x636f6c72

    if-ne v9, v1, :cond_64

    const/4 v12, -0x1

    move/from16 v11, v34

    if-ne v7, v12, :cond_65

    if-ne v11, v12, :cond_65

    .line 231
    invoke-virtual {v0}, Lr/o;->h()I

    move-result v1

    const v4, 0x6e636c78

    if-eq v1, v4, :cond_61

    const v4, 0x6e636c63

    if-ne v1, v4, :cond_60

    goto :goto_3e

    .line 232
    :cond_60
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Unsupported color type: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, Ls/d;->c(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v8, v1}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_41

    .line 233
    :cond_61
    :goto_3e
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v1

    .line 234
    invoke-virtual {v0}, Lr/o;->A()I

    move-result v4

    const/4 v8, 0x2

    .line 235
    invoke-virtual {v0, v8}, Lr/o;->H(I)V

    const/16 v7, 0x13

    if-ne v13, v7, :cond_62

    .line 236
    invoke-virtual {v0}, Lr/o;->u()I

    move-result v7

    and-int/lit16 v7, v7, 0x80

    if-eqz v7, :cond_62

    move v7, v3

    goto :goto_3f

    :cond_62
    const/4 v7, 0x0

    .line 237
    :goto_3f
    invoke-static {v1}, Lo/f;->f(I)I

    move-result v1

    if-eqz v7, :cond_63

    move v8, v3

    .line 238
    :cond_63
    invoke-static {v4}, Lo/f;->g(I)I

    move-result v29

    move v7, v1

    move/from16 v26, v8

    :goto_40
    move-object/from16 v8, v30

    move-object/from16 v15, v33

    goto/16 :goto_33

    :cond_64
    move/from16 v11, v34

    const/4 v12, -0x1

    :cond_65
    :goto_41
    move/from16 v29, v11

    goto :goto_40

    .line 239
    :goto_42
    invoke-static {v0}, LP1/x;->c(Lr/o;)LP1/x;

    move-result-object v1

    if-eqz v1, :cond_66

    .line 240
    iget-object v1, v1, LP1/x;->b:Ljava/lang/String;

    .line 241
    const-string v8, "video/dolby-vision"

    move-object/from16 v16, v1

    goto :goto_43

    :cond_66
    move-object/from16 v8, v30

    :goto_43
    move/from16 v29, v11

    move/from16 v30, v24

    move-object/from16 v15, v33

    goto/16 :goto_37

    :goto_44
    add-int v1, v27, v13

    move/from16 v2, p3

    move-object/from16 v4, p7

    move/from16 v27, v7

    move-object/from16 v11, v28

    move/from16 v10, v31

    move-object/from16 v3, v38

    move v7, v1

    move/from16 v31, v25

    move/from16 v28, v26

    move/from16 v1, p2

    goto/16 :goto_2

    :goto_45
    if-nez v30, :cond_67

    return-void

    .line 242
    :cond_67
    new-instance v0, Lo/m;

    invoke-direct {v0}, Lo/m;-><init>()V

    .line 243
    invoke-static/range {p4 .. p4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lo/m;->a:Ljava/lang/String;

    .line 244
    invoke-static/range {v30 .. v30}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lo/m;->m:Ljava/lang/String;

    move-object/from16 v9, v16

    .line 245
    iput-object v9, v0, Lo/m;->j:Ljava/lang/String;

    .line 246
    iput v5, v0, Lo/m;->t:I

    .line 247
    iput v6, v0, Lo/m;->u:I

    .line 248
    iput v14, v0, Lo/m;->x:F

    move/from16 v1, p5

    .line 249
    iput v1, v0, Lo/m;->w:I

    move-object/from16 v9, v17

    .line 250
    iput-object v9, v0, Lo/m;->y:[B

    move/from16 v3, v37

    .line 251
    iput v3, v0, Lo/m;->z:I

    move-object/from16 v9, v33

    .line 252
    iput-object v9, v0, Lo/m;->p:Ljava/util/List;

    move/from16 v12, v19

    .line 253
    iput v12, v0, Lo/m;->o:I

    move-object/from16 v3, v38

    .line 254
    iput-object v3, v0, Lo/m;->q:Lo/k;

    if-eqz v20, :cond_68

    .line 255
    invoke-virtual/range {v20 .. v20}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v9

    goto :goto_46

    :cond_68
    move-object v9, v2

    .line 256
    :goto_46
    new-instance v20, Lo/f;

    move/from16 v21, v7

    move/from16 v23, v11

    move/from16 v22, v26

    move-object/from16 v26, v9

    invoke-direct/range {v20 .. v26}, Lo/f;-><init>(IIIII[B)V

    move-object/from16 v1, v20

    .line 257
    iput-object v1, v0, Lo/m;->A:Lo/f;

    move-object/from16 v9, v32

    if-eqz v9, :cond_69

    .line 258
    iget-wide v1, v9, LL/X;->j:J

    .line 259
    invoke-static {v1, v2}, La/a;->O(J)I

    move-result v1

    .line 260
    iput v1, v0, Lo/m;->h:I

    .line 261
    iget-wide v1, v9, LL/X;->k:J

    .line 262
    invoke-static {v1, v2}, La/a;->O(J)I

    move-result v1

    .line 263
    iput v1, v0, Lo/m;->i:I

    .line 264
    :cond_69
    new-instance v1, Lo/n;

    invoke-direct {v1, v0}, Lo/n;-><init>(Lo/m;)V

    move-object/from16 v4, p7

    .line 265
    iput-object v1, v4, Ln0/d;->d:Ljava/lang/Object;

    return-void
.end method
