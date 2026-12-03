.class public final Ll1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll1/d;
.implements Lt/g;
.implements Lq0/l;
.implements LT/j;
.implements Lz0/A;


# static fields
.field public static l:La1/A;


# instance fields
.field public j:Ljava/lang/Object;

.field public k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    packed-switch p1, :pswitch_data_0

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Ll1/n;->j:Ljava/lang/Object;

    return-void

    .line 12
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    new-instance p1, Lr/o;

    invoke-direct {p1}, Lr/o;-><init>()V

    iput-object p1, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 14
    new-instance p1, Ly0/a;

    invoke-direct {p1}, Ly0/a;-><init>()V

    iput-object p1, p0, Ll1/n;->k:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    packed-switch p2, :pswitch_data_0

    .line 7
    new-instance p2, Lo0/e;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Lo0/e;-><init>(I)V

    invoke-direct {p0, p1, p2}, Ll1/n;-><init>(Landroid/content/Context;Lo0/e;)V

    return-void

    .line 8
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Ll1/n;->j:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroid/content/Context;Lo0/e;)V
    .locals 0

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 17
    iput-object p2, p0, Ll1/n;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, Ll1/n;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [LT/I;

    iput-object p1, p0, Ll1/n;->k:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(LT/p;J)LT/i;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-interface/range {p1 .. p1}, LT/p;->getPosition()J

    .line 4
    .line 5
    .line 6
    move-result-wide v5

    .line 7
    invoke-interface/range {p1 .. p1}, LT/p;->getLength()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    sub-long/2addr v1, v5

    .line 12
    const-wide/16 v3, 0x4e20

    .line 13
    .line 14
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    long-to-int v1, v1

    .line 19
    iget-object v2, v0, Ll1/n;->k:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Lr/o;

    .line 22
    .line 23
    invoke-virtual {v2, v1}, Lr/o;->D(I)V

    .line 24
    .line 25
    .line 26
    iget-object v3, v2, Lr/o;->a:[B

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    move-object/from16 v7, p1

    .line 30
    .line 31
    invoke-interface {v7, v3, v4, v1}, LT/p;->B([BII)V

    .line 32
    .line 33
    .line 34
    const/4 v1, -0x1

    .line 35
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    move v7, v1

    .line 41
    move-wide v10, v3

    .line 42
    :goto_0
    invoke-virtual {v2}, Lr/o;->a()I

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    const/4 v9, 0x4

    .line 47
    if-lt v8, v9, :cond_e

    .line 48
    .line 49
    iget-object v8, v2, Lr/o;->a:[B

    .line 50
    .line 51
    iget v12, v2, Lr/o;->b:I

    .line 52
    .line 53
    invoke-static {v8, v12}, LY/b;->a([BI)I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    const/4 v12, 0x1

    .line 58
    const/16 v13, 0x1ba

    .line 59
    .line 60
    if-eq v8, v13, :cond_0

    .line 61
    .line 62
    invoke-virtual {v2, v12}, Lr/o;->H(I)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {v2, v9}, Lr/o;->H(I)V

    .line 67
    .line 68
    .line 69
    invoke-static {v2}, Lz0/x;->c(Lr/o;)J

    .line 70
    .line 71
    .line 72
    move-result-wide v14

    .line 73
    cmp-long v1, v14, v3

    .line 74
    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    iget-object v1, v0, Ll1/n;->j:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v1, Lr/t;

    .line 80
    .line 81
    invoke-virtual {v1, v14, v15}, Lr/t;->b(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide v14

    .line 85
    cmp-long v1, v14, p2

    .line 86
    .line 87
    if-lez v1, :cond_2

    .line 88
    .line 89
    cmp-long v1, v10, v3

    .line 90
    .line 91
    if-nez v1, :cond_1

    .line 92
    .line 93
    new-instance v1, LT/i;

    .line 94
    .line 95
    const/4 v2, -0x1

    .line 96
    move-wide v3, v14

    .line 97
    invoke-direct/range {v1 .. v6}, LT/i;-><init>(IJJ)V

    .line 98
    .line 99
    .line 100
    return-object v1

    .line 101
    :cond_1
    int-to-long v1, v7

    .line 102
    add-long v11, v5, v1

    .line 103
    .line 104
    new-instance v7, LT/i;

    .line 105
    .line 106
    const/4 v8, 0x0

    .line 107
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    invoke-direct/range {v7 .. v12}, LT/i;-><init>(IJJ)V

    .line 113
    .line 114
    .line 115
    return-object v7

    .line 116
    :cond_2
    move-wide v7, v14

    .line 117
    const-wide/32 v10, 0x186a0

    .line 118
    .line 119
    .line 120
    add-long v14, v7, v10

    .line 121
    .line 122
    cmp-long v1, v14, p2

    .line 123
    .line 124
    if-lez v1, :cond_3

    .line 125
    .line 126
    iget v1, v2, Lr/o;->b:I

    .line 127
    .line 128
    int-to-long v1, v1

    .line 129
    add-long v11, v5, v1

    .line 130
    .line 131
    new-instance v7, LT/i;

    .line 132
    .line 133
    const/4 v8, 0x0

    .line 134
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    invoke-direct/range {v7 .. v12}, LT/i;-><init>(IJJ)V

    .line 140
    .line 141
    .line 142
    return-object v7

    .line 143
    :cond_3
    iget v1, v2, Lr/o;->b:I

    .line 144
    .line 145
    move-wide v10, v7

    .line 146
    move v7, v1

    .line 147
    :cond_4
    iget v1, v2, Lr/o;->c:I

    .line 148
    .line 149
    invoke-virtual {v2}, Lr/o;->a()I

    .line 150
    .line 151
    .line 152
    move-result v8

    .line 153
    const/16 v14, 0xa

    .line 154
    .line 155
    if-ge v8, v14, :cond_5

    .line 156
    .line 157
    invoke-virtual {v2, v1}, Lr/o;->G(I)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_2

    .line 161
    .line 162
    :cond_5
    const/16 v8, 0x9

    .line 163
    .line 164
    invoke-virtual {v2, v8}, Lr/o;->H(I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Lr/o;->u()I

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    and-int/lit8 v8, v8, 0x7

    .line 172
    .line 173
    invoke-virtual {v2}, Lr/o;->a()I

    .line 174
    .line 175
    .line 176
    move-result v14

    .line 177
    if-ge v14, v8, :cond_6

    .line 178
    .line 179
    invoke-virtual {v2, v1}, Lr/o;->G(I)V

    .line 180
    .line 181
    .line 182
    goto :goto_2

    .line 183
    :cond_6
    invoke-virtual {v2, v8}, Lr/o;->H(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2}, Lr/o;->a()I

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    if-ge v8, v9, :cond_7

    .line 191
    .line 192
    invoke-virtual {v2, v1}, Lr/o;->G(I)V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_7
    iget-object v8, v2, Lr/o;->a:[B

    .line 197
    .line 198
    iget v14, v2, Lr/o;->b:I

    .line 199
    .line 200
    invoke-static {v8, v14}, LY/b;->a([BI)I

    .line 201
    .line 202
    .line 203
    move-result v8

    .line 204
    const/16 v14, 0x1bb

    .line 205
    .line 206
    if-ne v8, v14, :cond_9

    .line 207
    .line 208
    invoke-virtual {v2, v9}, Lr/o;->H(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Lr/o;->A()I

    .line 212
    .line 213
    .line 214
    move-result v8

    .line 215
    invoke-virtual {v2}, Lr/o;->a()I

    .line 216
    .line 217
    .line 218
    move-result v14

    .line 219
    if-ge v14, v8, :cond_8

    .line 220
    .line 221
    invoke-virtual {v2, v1}, Lr/o;->G(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_8
    invoke-virtual {v2, v8}, Lr/o;->H(I)V

    .line 226
    .line 227
    .line 228
    :cond_9
    :goto_1
    invoke-virtual {v2}, Lr/o;->a()I

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    if-lt v8, v9, :cond_d

    .line 233
    .line 234
    iget-object v8, v2, Lr/o;->a:[B

    .line 235
    .line 236
    iget v14, v2, Lr/o;->b:I

    .line 237
    .line 238
    invoke-static {v8, v14}, LY/b;->a([BI)I

    .line 239
    .line 240
    .line 241
    move-result v8

    .line 242
    if-eq v8, v13, :cond_d

    .line 243
    .line 244
    const/16 v14, 0x1b9

    .line 245
    .line 246
    if-ne v8, v14, :cond_a

    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_a
    ushr-int/lit8 v8, v8, 0x8

    .line 250
    .line 251
    if-eq v8, v12, :cond_b

    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_b
    invoke-virtual {v2, v9}, Lr/o;->H(I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2}, Lr/o;->a()I

    .line 258
    .line 259
    .line 260
    move-result v8

    .line 261
    const/4 v14, 0x2

    .line 262
    if-ge v8, v14, :cond_c

    .line 263
    .line 264
    invoke-virtual {v2, v1}, Lr/o;->G(I)V

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_c
    invoke-virtual {v2}, Lr/o;->A()I

    .line 269
    .line 270
    .line 271
    move-result v8

    .line 272
    iget v14, v2, Lr/o;->c:I

    .line 273
    .line 274
    iget v15, v2, Lr/o;->b:I

    .line 275
    .line 276
    add-int/2addr v15, v8

    .line 277
    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    .line 278
    .line 279
    .line 280
    move-result v8

    .line 281
    invoke-virtual {v2, v8}, Lr/o;->G(I)V

    .line 282
    .line 283
    .line 284
    goto :goto_1

    .line 285
    :cond_d
    :goto_2
    iget v1, v2, Lr/o;->b:I

    .line 286
    .line 287
    goto/16 :goto_0

    .line 288
    .line 289
    :cond_e
    cmp-long v2, v10, v3

    .line 290
    .line 291
    if-eqz v2, :cond_f

    .line 292
    .line 293
    int-to-long v1, v1

    .line 294
    add-long v12, v5, v1

    .line 295
    .line 296
    new-instance v8, LT/i;

    .line 297
    .line 298
    const/4 v9, -0x2

    .line 299
    invoke-direct/range {v8 .. v13}, LT/i;-><init>(IJJ)V

    .line 300
    .line 301
    .line 302
    return-object v8

    .line 303
    :cond_f
    sget-object v1, LT/i;->d:LT/i;

    .line 304
    .line 305
    return-object v1
.end method

.method public b(Lr/t;LT/q;Lz0/E;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Lr/o;)V
    .locals 10

    .line 1
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lz0/C;

    .line 4
    .line 5
    iget-object v1, v0, Lz0/C;->h:Landroid/util/SparseArray;

    .line 6
    .line 7
    iget-object v2, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LT/K;

    .line 10
    .line 11
    invoke-virtual {p1}, Lr/o;->u()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    invoke-virtual {p1}, Lr/o;->u()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    and-int/lit16 v3, v3, 0x80

    .line 23
    .line 24
    if-nez v3, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    const/4 v3, 0x6

    .line 28
    invoke-virtual {p1, v3}, Lr/o;->H(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lr/o;->a()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const/4 v4, 0x4

    .line 36
    div-int/2addr v3, v4

    .line 37
    const/4 v5, 0x0

    .line 38
    move v6, v5

    .line 39
    :goto_0
    if-ge v6, v3, :cond_4

    .line 40
    .line 41
    iget-object v7, v2, LT/K;->b:[B

    .line 42
    .line 43
    invoke-virtual {p1, v7, v5, v4}, Lr/o;->f([BII)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2, v5}, LT/K;->q(I)V

    .line 47
    .line 48
    .line 49
    const/16 v7, 0x10

    .line 50
    .line 51
    invoke-virtual {v2, v7}, LT/K;->i(I)I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    const/4 v8, 0x3

    .line 56
    invoke-virtual {v2, v8}, LT/K;->t(I)V

    .line 57
    .line 58
    .line 59
    const/16 v8, 0xd

    .line 60
    .line 61
    if-nez v7, :cond_2

    .line 62
    .line 63
    invoke-virtual {v2, v8}, LT/K;->t(I)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {v2, v8}, LT/K;->i(I)I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-virtual {v1, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    if-nez v8, :cond_3

    .line 76
    .line 77
    new-instance v8, Lz0/B;

    .line 78
    .line 79
    new-instance v9, Lo0/j;

    .line 80
    .line 81
    invoke-direct {v9, v0, v7}, Lo0/j;-><init>(Lz0/C;I)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v8, v9}, Lz0/B;-><init>(Lz0/A;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v7, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget v7, v0, Lz0/C;->n:I

    .line 91
    .line 92
    add-int/lit8 v7, v7, 0x1

    .line 93
    .line 94
    iput v7, v0, Lz0/C;->n:I

    .line 95
    .line 96
    :cond_3
    :goto_1
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    iget p1, v0, Lz0/C;->a:I

    .line 100
    .line 101
    const/4 v0, 0x2

    .line 102
    if-eq p1, v0, :cond_5

    .line 103
    .line 104
    invoke-virtual {v1, v5}, Landroid/util/SparseArray;->remove(I)V

    .line 105
    .line 106
    .line 107
    :cond_5
    :goto_2
    return-void
.end method

.method public e()Lt/h;
    .locals 3

    .line 1
    new-instance v0, Lt/l;

    .line 2
    .line 3
    iget-object v1, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Landroid/content/Context;

    .line 6
    .line 7
    iget-object v2, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lo0/e;

    .line 10
    .line 11
    invoke-virtual {v2}, Lo0/e;->e()Lt/h;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Lt/l;-><init>(Landroid/content/Context;Lt/h;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public f([BIILq0/k;Lr/c;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, Ll1/n;->j:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lr/o;

    .line 8
    .line 9
    add-int v3, v0, p3

    .line 10
    .line 11
    move-object/from16 v4, p1

    .line 12
    .line 13
    invoke-virtual {v2, v4, v3}, Lr/o;->E([BI)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v2, v0}, Lr/o;->G(I)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    :try_start_0
    invoke-static {v2}, Ly0/i;->d(Lr/o;)V
    :try_end_0
    .catch Lo/D; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    :goto_0
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_1
    const/4 v4, 0x0

    .line 46
    const/4 v5, -0x1

    .line 47
    move v7, v4

    .line 48
    move v6, v5

    .line 49
    :goto_2
    const/4 v9, 0x1

    .line 50
    const/4 v10, 0x2

    .line 51
    if-ne v6, v5, :cond_5

    .line 52
    .line 53
    iget v7, v2, Lr/o;->b:I

    .line 54
    .line 55
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 56
    .line 57
    invoke-virtual {v2, v6}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    if-nez v6, :cond_2

    .line 62
    .line 63
    move v6, v4

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    const-string v11, "STYLE"

    .line 66
    .line 67
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v11

    .line 71
    if-eqz v11, :cond_3

    .line 72
    .line 73
    move v6, v10

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const-string v10, "NOTE"

    .line 76
    .line 77
    invoke-virtual {v6, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_4

    .line 82
    .line 83
    move v6, v9

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    const/4 v6, 0x3

    .line 86
    goto :goto_2

    .line 87
    :cond_5
    invoke-virtual {v2, v7}, Lr/o;->G(I)V

    .line 88
    .line 89
    .line 90
    if-eqz v6, :cond_3b

    .line 91
    .line 92
    if-ne v6, v9, :cond_6

    .line 93
    .line 94
    :goto_3
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 95
    .line 96
    invoke-virtual {v2, v4}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-nez v4, :cond_1

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_6
    const/4 v7, 0x0

    .line 108
    if-ne v6, v10, :cond_36

    .line 109
    .line 110
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_35

    .line 115
    .line 116
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 117
    .line 118
    invoke-virtual {v2, v6}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    iget-object v6, v1, Ll1/n;->k:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v6, Ly0/a;

    .line 124
    .line 125
    iget-object v11, v6, Ly0/a;->a:Lr/o;

    .line 126
    .line 127
    iget-object v6, v6, Ly0/a;->b:Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 130
    .line 131
    .line 132
    iget v12, v2, Lr/o;->b:I

    .line 133
    .line 134
    :goto_4
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 135
    .line 136
    invoke-virtual {v2, v13}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v13

    .line 140
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v13

    .line 144
    if-eqz v13, :cond_34

    .line 145
    .line 146
    iget-object v13, v2, Lr/o;->a:[B

    .line 147
    .line 148
    iget v14, v2, Lr/o;->b:I

    .line 149
    .line 150
    invoke-virtual {v11, v13, v14}, Lr/o;->E([BI)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v11, v12}, Lr/o;->G(I)V

    .line 154
    .line 155
    .line 156
    new-instance v12, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    :goto_5
    invoke-static {v11}, Ly0/a;->c(Lr/o;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v11}, Lr/o;->a()I

    .line 165
    .line 166
    .line 167
    move-result v13

    .line 168
    const-string v14, "{"

    .line 169
    .line 170
    const-string v15, ""

    .line 171
    .line 172
    const/4 v8, 0x5

    .line 173
    if-ge v13, v8, :cond_7

    .line 174
    .line 175
    :goto_6
    move-object v8, v7

    .line 176
    goto/16 :goto_a

    .line 177
    .line 178
    :cond_7
    sget-object v13, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 179
    .line 180
    invoke-virtual {v11, v8, v13}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    const-string v13, "::cue"

    .line 185
    .line 186
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v8

    .line 190
    if-nez v8, :cond_8

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_8
    iget v8, v11, Lr/o;->b:I

    .line 194
    .line 195
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v13

    .line 199
    if-nez v13, :cond_9

    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_9
    invoke-virtual {v14, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v16

    .line 206
    if-eqz v16, :cond_a

    .line 207
    .line 208
    invoke-virtual {v11, v8}, Lr/o;->G(I)V

    .line 209
    .line 210
    .line 211
    move-object v8, v15

    .line 212
    goto :goto_a

    .line 213
    :cond_a
    const-string v8, "("

    .line 214
    .line 215
    invoke-virtual {v8, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    if-eqz v8, :cond_d

    .line 220
    .line 221
    iget v8, v11, Lr/o;->b:I

    .line 222
    .line 223
    iget v13, v11, Lr/o;->c:I

    .line 224
    .line 225
    move/from16 v16, v4

    .line 226
    .line 227
    :goto_7
    if-ge v8, v13, :cond_c

    .line 228
    .line 229
    if-nez v16, :cond_c

    .line 230
    .line 231
    iget-object v10, v11, Lr/o;->a:[B

    .line 232
    .line 233
    add-int/lit8 v16, v8, 0x1

    .line 234
    .line 235
    aget-byte v8, v10, v8

    .line 236
    .line 237
    int-to-char v8, v8

    .line 238
    const/16 v10, 0x29

    .line 239
    .line 240
    if-ne v8, v10, :cond_b

    .line 241
    .line 242
    move v8, v9

    .line 243
    goto :goto_8

    .line 244
    :cond_b
    move v8, v4

    .line 245
    :goto_8
    move/from16 v10, v16

    .line 246
    .line 247
    move/from16 v16, v8

    .line 248
    .line 249
    move v8, v10

    .line 250
    const/4 v10, 0x2

    .line 251
    goto :goto_7

    .line 252
    :cond_c
    add-int/lit8 v8, v8, -0x1

    .line 253
    .line 254
    iget v10, v11, Lr/o;->b:I

    .line 255
    .line 256
    sub-int/2addr v8, v10

    .line 257
    sget-object v10, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 258
    .line 259
    invoke-virtual {v11, v8, v10}, Lr/o;->s(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v8

    .line 263
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v8

    .line 267
    goto :goto_9

    .line 268
    :cond_d
    move-object v8, v7

    .line 269
    :goto_9
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    const-string v13, ")"

    .line 274
    .line 275
    invoke-virtual {v13, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v10

    .line 279
    if-nez v10, :cond_e

    .line 280
    .line 281
    goto :goto_6

    .line 282
    :cond_e
    :goto_a
    if-eqz v8, :cond_32

    .line 283
    .line 284
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v10

    .line 288
    invoke-virtual {v14, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    move-result v10

    .line 292
    if-nez v10, :cond_f

    .line 293
    .line 294
    goto/16 :goto_1b

    .line 295
    .line 296
    :cond_f
    new-instance v10, Ly0/b;

    .line 297
    .line 298
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 299
    .line 300
    .line 301
    iput-object v15, v10, Ly0/b;->a:Ljava/lang/String;

    .line 302
    .line 303
    iput-object v15, v10, Ly0/b;->b:Ljava/lang/String;

    .line 304
    .line 305
    sget-object v13, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 306
    .line 307
    iput-object v13, v10, Ly0/b;->c:Ljava/util/Set;

    .line 308
    .line 309
    iput-object v15, v10, Ly0/b;->d:Ljava/lang/String;

    .line 310
    .line 311
    iput-object v7, v10, Ly0/b;->e:Ljava/lang/String;

    .line 312
    .line 313
    iput-boolean v4, v10, Ly0/b;->g:Z

    .line 314
    .line 315
    iput-boolean v4, v10, Ly0/b;->i:Z

    .line 316
    .line 317
    iput v5, v10, Ly0/b;->j:I

    .line 318
    .line 319
    iput v5, v10, Ly0/b;->k:I

    .line 320
    .line 321
    iput v5, v10, Ly0/b;->l:I

    .line 322
    .line 323
    iput v5, v10, Ly0/b;->m:I

    .line 324
    .line 325
    iput v5, v10, Ly0/b;->n:I

    .line 326
    .line 327
    iput v5, v10, Ly0/b;->p:I

    .line 328
    .line 329
    iput-boolean v4, v10, Ly0/b;->q:Z

    .line 330
    .line 331
    invoke-virtual {v15, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    move-result v13

    .line 335
    if-eqz v13, :cond_10

    .line 336
    .line 337
    goto :goto_d

    .line 338
    :cond_10
    const/16 v13, 0x5b

    .line 339
    .line 340
    invoke-virtual {v8, v13}, Ljava/lang/String;->indexOf(I)I

    .line 341
    .line 342
    .line 343
    move-result v13

    .line 344
    if-eq v13, v5, :cond_12

    .line 345
    .line 346
    sget-object v14, Ly0/a;->c:Ljava/util/regex/Pattern;

    .line 347
    .line 348
    invoke-virtual {v8, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v7

    .line 352
    invoke-virtual {v14, v7}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 353
    .line 354
    .line 355
    move-result-object v7

    .line 356
    invoke-virtual {v7}, Ljava/util/regex/Matcher;->matches()Z

    .line 357
    .line 358
    .line 359
    move-result v14

    .line 360
    if-eqz v14, :cond_11

    .line 361
    .line 362
    invoke-virtual {v7, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v7

    .line 366
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    .line 368
    .line 369
    iput-object v7, v10, Ly0/b;->d:Ljava/lang/String;

    .line 370
    .line 371
    :cond_11
    invoke-virtual {v8, v4, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v8

    .line 375
    :cond_12
    sget v7, Lr/w;->a:I

    .line 376
    .line 377
    const-string v7, "\\."

    .line 378
    .line 379
    invoke-virtual {v8, v7, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    aget-object v8, v7, v4

    .line 384
    .line 385
    const/16 v13, 0x23

    .line 386
    .line 387
    invoke-virtual {v8, v13}, Ljava/lang/String;->indexOf(I)I

    .line 388
    .line 389
    .line 390
    move-result v13

    .line 391
    if-eq v13, v5, :cond_13

    .line 392
    .line 393
    invoke-virtual {v8, v4, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v14

    .line 397
    iput-object v14, v10, Ly0/b;->b:Ljava/lang/String;

    .line 398
    .line 399
    add-int/lit8 v13, v13, 0x1

    .line 400
    .line 401
    invoke-virtual {v8, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v8

    .line 405
    iput-object v8, v10, Ly0/b;->a:Ljava/lang/String;

    .line 406
    .line 407
    goto :goto_b

    .line 408
    :cond_13
    iput-object v8, v10, Ly0/b;->b:Ljava/lang/String;

    .line 409
    .line 410
    :goto_b
    array-length v8, v7

    .line 411
    if-le v8, v9, :cond_15

    .line 412
    .line 413
    array-length v8, v7

    .line 414
    array-length v13, v7

    .line 415
    if-gt v8, v13, :cond_14

    .line 416
    .line 417
    move v13, v9

    .line 418
    goto :goto_c

    .line 419
    :cond_14
    move v13, v4

    .line 420
    :goto_c
    invoke-static {v13}, Lr/k;->c(Z)V

    .line 421
    .line 422
    .line 423
    invoke-static {v7, v9, v8}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    check-cast v7, [Ljava/lang/String;

    .line 428
    .line 429
    new-instance v8, Ljava/util/HashSet;

    .line 430
    .line 431
    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    invoke-direct {v8, v7}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 436
    .line 437
    .line 438
    iput-object v8, v10, Ly0/b;->c:Ljava/util/Set;

    .line 439
    .line 440
    :cond_15
    :goto_d
    move v7, v4

    .line 441
    const/4 v8, 0x0

    .line 442
    :goto_e
    const-string v13, "}"

    .line 443
    .line 444
    if-nez v7, :cond_30

    .line 445
    .line 446
    iget v7, v11, Lr/o;->b:I

    .line 447
    .line 448
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v8

    .line 452
    if-eqz v8, :cond_17

    .line 453
    .line 454
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 455
    .line 456
    .line 457
    move-result v14

    .line 458
    if-eqz v14, :cond_16

    .line 459
    .line 460
    goto :goto_f

    .line 461
    :cond_16
    move v14, v4

    .line 462
    goto :goto_10

    .line 463
    :cond_17
    :goto_f
    move v14, v9

    .line 464
    :goto_10
    if-nez v14, :cond_2f

    .line 465
    .line 466
    invoke-virtual {v11, v7}, Lr/o;->G(I)V

    .line 467
    .line 468
    .line 469
    invoke-static {v11}, Ly0/a;->c(Lr/o;)V

    .line 470
    .line 471
    .line 472
    invoke-static {v11, v6}, Ly0/a;->a(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v7

    .line 476
    invoke-virtual {v15, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result v16

    .line 480
    if-eqz v16, :cond_18

    .line 481
    .line 482
    goto/16 :goto_1a

    .line 483
    .line 484
    :cond_18
    const-string v4, ":"

    .line 485
    .line 486
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    if-nez v4, :cond_19

    .line 495
    .line 496
    goto/16 :goto_1a

    .line 497
    .line 498
    :cond_19
    invoke-static {v11}, Ly0/a;->c(Lr/o;)V

    .line 499
    .line 500
    .line 501
    new-instance v4, Ljava/lang/StringBuilder;

    .line 502
    .line 503
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 504
    .line 505
    .line 506
    const/4 v5, 0x0

    .line 507
    :goto_11
    const-string v9, ";"

    .line 508
    .line 509
    if-nez v5, :cond_1d

    .line 510
    .line 511
    iget v1, v11, Lr/o;->b:I

    .line 512
    .line 513
    move/from16 v18, v5

    .line 514
    .line 515
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v5

    .line 519
    if-nez v5, :cond_1a

    .line 520
    .line 521
    const/4 v1, 0x0

    .line 522
    goto :goto_13

    .line 523
    :cond_1a
    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 524
    .line 525
    .line 526
    move-result v19

    .line 527
    if-nez v19, :cond_1c

    .line 528
    .line 529
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v9

    .line 533
    if-eqz v9, :cond_1b

    .line 534
    .line 535
    goto :goto_12

    .line 536
    :cond_1b
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 537
    .line 538
    .line 539
    move-object/from16 v1, p0

    .line 540
    .line 541
    move/from16 v5, v18

    .line 542
    .line 543
    goto :goto_11

    .line 544
    :cond_1c
    :goto_12
    invoke-virtual {v11, v1}, Lr/o;->G(I)V

    .line 545
    .line 546
    .line 547
    const/4 v5, 0x1

    .line 548
    move-object/from16 v1, p0

    .line 549
    .line 550
    goto :goto_11

    .line 551
    :cond_1d
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v1

    .line 555
    :goto_13
    if-eqz v1, :cond_2f

    .line 556
    .line 557
    invoke-virtual {v15, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    if-eqz v4, :cond_1e

    .line 562
    .line 563
    goto/16 :goto_1a

    .line 564
    .line 565
    :cond_1e
    iget v4, v11, Lr/o;->b:I

    .line 566
    .line 567
    invoke-static {v11, v6}, Ly0/a;->b(Lr/o;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v5

    .line 571
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v9

    .line 575
    if-eqz v9, :cond_1f

    .line 576
    .line 577
    goto :goto_14

    .line 578
    :cond_1f
    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    move-result v5

    .line 582
    if-eqz v5, :cond_2f

    .line 583
    .line 584
    invoke-virtual {v11, v4}, Lr/o;->G(I)V

    .line 585
    .line 586
    .line 587
    :goto_14
    const-string v4, "color"

    .line 588
    .line 589
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 590
    .line 591
    .line 592
    move-result v4

    .line 593
    if-eqz v4, :cond_20

    .line 594
    .line 595
    const/4 v4, 0x1

    .line 596
    invoke-static {v1, v4}, Lr/b;->a(Ljava/lang/String;Z)I

    .line 597
    .line 598
    .line 599
    move-result v1

    .line 600
    iput v1, v10, Ly0/b;->f:I

    .line 601
    .line 602
    iput-boolean v4, v10, Ly0/b;->g:Z

    .line 603
    .line 604
    goto/16 :goto_1a

    .line 605
    .line 606
    :cond_20
    const/4 v4, 0x1

    .line 607
    const-string v5, "background-color"

    .line 608
    .line 609
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 610
    .line 611
    .line 612
    move-result v5

    .line 613
    if-eqz v5, :cond_21

    .line 614
    .line 615
    invoke-static {v1, v4}, Lr/b;->a(Ljava/lang/String;Z)I

    .line 616
    .line 617
    .line 618
    move-result v1

    .line 619
    iput v1, v10, Ly0/b;->h:I

    .line 620
    .line 621
    iput-boolean v4, v10, Ly0/b;->i:Z

    .line 622
    .line 623
    goto/16 :goto_1a

    .line 624
    .line 625
    :cond_21
    const-string v5, "ruby-position"

    .line 626
    .line 627
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 628
    .line 629
    .line 630
    move-result v5

    .line 631
    if-eqz v5, :cond_23

    .line 632
    .line 633
    const-string v5, "over"

    .line 634
    .line 635
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 636
    .line 637
    .line 638
    move-result v5

    .line 639
    if-eqz v5, :cond_22

    .line 640
    .line 641
    iput v4, v10, Ly0/b;->p:I

    .line 642
    .line 643
    goto/16 :goto_1a

    .line 644
    .line 645
    :cond_22
    const-string v4, "under"

    .line 646
    .line 647
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 648
    .line 649
    .line 650
    move-result v1

    .line 651
    if-eqz v1, :cond_2f

    .line 652
    .line 653
    const/4 v1, 0x2

    .line 654
    iput v1, v10, Ly0/b;->p:I

    .line 655
    .line 656
    goto/16 :goto_1a

    .line 657
    .line 658
    :cond_23
    const-string v4, "text-combine-upright"

    .line 659
    .line 660
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 661
    .line 662
    .line 663
    move-result v4

    .line 664
    if-eqz v4, :cond_26

    .line 665
    .line 666
    const-string v4, "all"

    .line 667
    .line 668
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v4

    .line 672
    if-nez v4, :cond_25

    .line 673
    .line 674
    const-string v4, "digits"

    .line 675
    .line 676
    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 677
    .line 678
    .line 679
    move-result v1

    .line 680
    if-eqz v1, :cond_24

    .line 681
    .line 682
    goto :goto_15

    .line 683
    :cond_24
    const/4 v1, 0x0

    .line 684
    goto :goto_16

    .line 685
    :cond_25
    :goto_15
    const/4 v1, 0x1

    .line 686
    :goto_16
    iput-boolean v1, v10, Ly0/b;->q:Z

    .line 687
    .line 688
    goto/16 :goto_1a

    .line 689
    .line 690
    :cond_26
    const-string v4, "text-decoration"

    .line 691
    .line 692
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v4

    .line 696
    if-eqz v4, :cond_27

    .line 697
    .line 698
    const-string v4, "underline"

    .line 699
    .line 700
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    move-result v1

    .line 704
    if-eqz v1, :cond_2f

    .line 705
    .line 706
    const/4 v4, 0x1

    .line 707
    iput v4, v10, Ly0/b;->k:I

    .line 708
    .line 709
    goto/16 :goto_1a

    .line 710
    .line 711
    :cond_27
    const-string v4, "font-family"

    .line 712
    .line 713
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 714
    .line 715
    .line 716
    move-result v4

    .line 717
    if-eqz v4, :cond_28

    .line 718
    .line 719
    invoke-static {v1}, La/a;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v1

    .line 723
    iput-object v1, v10, Ly0/b;->e:Ljava/lang/String;

    .line 724
    .line 725
    goto/16 :goto_1a

    .line 726
    .line 727
    :cond_28
    const-string v4, "font-weight"

    .line 728
    .line 729
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 730
    .line 731
    .line 732
    move-result v4

    .line 733
    if-eqz v4, :cond_29

    .line 734
    .line 735
    const-string v4, "bold"

    .line 736
    .line 737
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 738
    .line 739
    .line 740
    move-result v1

    .line 741
    if-eqz v1, :cond_2f

    .line 742
    .line 743
    const/4 v4, 0x1

    .line 744
    iput v4, v10, Ly0/b;->l:I

    .line 745
    .line 746
    goto/16 :goto_1a

    .line 747
    .line 748
    :cond_29
    const/4 v4, 0x1

    .line 749
    const-string v5, "font-style"

    .line 750
    .line 751
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 752
    .line 753
    .line 754
    move-result v5

    .line 755
    if-eqz v5, :cond_2a

    .line 756
    .line 757
    const-string v5, "italic"

    .line 758
    .line 759
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 760
    .line 761
    .line 762
    move-result v1

    .line 763
    if-eqz v1, :cond_2f

    .line 764
    .line 765
    iput v4, v10, Ly0/b;->m:I

    .line 766
    .line 767
    goto/16 :goto_1a

    .line 768
    .line 769
    :cond_2a
    const-string v4, "font-size"

    .line 770
    .line 771
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 772
    .line 773
    .line 774
    move-result v4

    .line 775
    if-eqz v4, :cond_2f

    .line 776
    .line 777
    sget-object v4, Ly0/a;->d:Ljava/util/regex/Pattern;

    .line 778
    .line 779
    invoke-static {v1}, La/a;->S(Ljava/lang/String;)Ljava/lang/String;

    .line 780
    .line 781
    .line 782
    move-result-object v5

    .line 783
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 784
    .line 785
    .line 786
    move-result-object v4

    .line 787
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 788
    .line 789
    .line 790
    move-result v5

    .line 791
    if-nez v5, :cond_2b

    .line 792
    .line 793
    new-instance v4, Ljava/lang/StringBuilder;

    .line 794
    .line 795
    const-string v5, "Invalid font-size: \'"

    .line 796
    .line 797
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 798
    .line 799
    .line 800
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 801
    .line 802
    .line 803
    const-string v1, "\'."

    .line 804
    .line 805
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 806
    .line 807
    .line 808
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v1

    .line 812
    const-string v4, "WebvttCssParser"

    .line 813
    .line 814
    invoke-static {v4, v1}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 815
    .line 816
    .line 817
    goto :goto_1a

    .line 818
    :cond_2b
    const/4 v1, 0x2

    .line 819
    invoke-virtual {v4, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 824
    .line 825
    .line 826
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 827
    .line 828
    .line 829
    move-result v1

    .line 830
    sparse-switch v1, :sswitch_data_0

    .line 831
    .line 832
    .line 833
    :goto_17
    const/4 v1, -0x1

    .line 834
    goto :goto_18

    .line 835
    :sswitch_0
    const-string v1, "px"

    .line 836
    .line 837
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 838
    .line 839
    .line 840
    move-result v1

    .line 841
    if-nez v1, :cond_2c

    .line 842
    .line 843
    goto :goto_17

    .line 844
    :cond_2c
    const/4 v1, 0x2

    .line 845
    goto :goto_18

    .line 846
    :sswitch_1
    const-string v1, "em"

    .line 847
    .line 848
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    move-result v1

    .line 852
    if-nez v1, :cond_2d

    .line 853
    .line 854
    goto :goto_17

    .line 855
    :cond_2d
    const/4 v1, 0x1

    .line 856
    goto :goto_18

    .line 857
    :sswitch_2
    const-string v1, "%"

    .line 858
    .line 859
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 860
    .line 861
    .line 862
    move-result v1

    .line 863
    if-nez v1, :cond_2e

    .line 864
    .line 865
    goto :goto_17

    .line 866
    :cond_2e
    const/4 v1, 0x0

    .line 867
    :goto_18
    packed-switch v1, :pswitch_data_0

    .line 868
    .line 869
    .line 870
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 871
    .line 872
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 873
    .line 874
    .line 875
    throw v0

    .line 876
    :pswitch_0
    const/4 v1, 0x1

    .line 877
    iput v1, v10, Ly0/b;->n:I

    .line 878
    .line 879
    goto :goto_19

    .line 880
    :pswitch_1
    const/4 v1, 0x1

    .line 881
    const/4 v5, 0x2

    .line 882
    iput v5, v10, Ly0/b;->n:I

    .line 883
    .line 884
    goto :goto_19

    .line 885
    :pswitch_2
    const/4 v1, 0x1

    .line 886
    const/4 v5, 0x3

    .line 887
    iput v5, v10, Ly0/b;->n:I

    .line 888
    .line 889
    :goto_19
    invoke-virtual {v4, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v4

    .line 893
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 894
    .line 895
    .line 896
    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 897
    .line 898
    .line 899
    move-result v1

    .line 900
    iput v1, v10, Ly0/b;->o:F

    .line 901
    .line 902
    :cond_2f
    :goto_1a
    move-object/from16 v1, p0

    .line 903
    .line 904
    move v7, v14

    .line 905
    const/4 v4, 0x0

    .line 906
    const/4 v5, -0x1

    .line 907
    const/4 v9, 0x1

    .line 908
    goto/16 :goto_e

    .line 909
    .line 910
    :cond_30
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 911
    .line 912
    .line 913
    move-result v1

    .line 914
    if-eqz v1, :cond_31

    .line 915
    .line 916
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 917
    .line 918
    .line 919
    :cond_31
    move-object/from16 v1, p0

    .line 920
    .line 921
    const/4 v4, 0x0

    .line 922
    const/4 v5, -0x1

    .line 923
    const/4 v7, 0x0

    .line 924
    const/4 v9, 0x1

    .line 925
    const/4 v10, 0x2

    .line 926
    goto/16 :goto_5

    .line 927
    .line 928
    :cond_32
    :goto_1b
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 929
    .line 930
    .line 931
    :cond_33
    :goto_1c
    move-object/from16 v1, p0

    .line 932
    .line 933
    goto/16 :goto_1

    .line 934
    .line 935
    :cond_34
    move-object/from16 v1, p0

    .line 936
    .line 937
    goto/16 :goto_4

    .line 938
    .line 939
    :cond_35
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 940
    .line 941
    const-string v1, "A style block was found after the first cue."

    .line 942
    .line 943
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 944
    .line 945
    .line 946
    throw v0

    .line 947
    :cond_36
    const/4 v5, 0x3

    .line 948
    if-ne v6, v5, :cond_33

    .line 949
    .line 950
    sget-object v1, Ly0/h;->a:Ljava/util/regex/Pattern;

    .line 951
    .line 952
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 953
    .line 954
    invoke-virtual {v2, v1}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 955
    .line 956
    .line 957
    move-result-object v4

    .line 958
    if-nez v4, :cond_37

    .line 959
    .line 960
    const/4 v7, 0x0

    .line 961
    goto :goto_1d

    .line 962
    :cond_37
    sget-object v5, Ly0/h;->a:Ljava/util/regex/Pattern;

    .line 963
    .line 964
    invoke-virtual {v5, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 965
    .line 966
    .line 967
    move-result-object v6

    .line 968
    invoke-virtual {v6}, Ljava/util/regex/Matcher;->matches()Z

    .line 969
    .line 970
    .line 971
    move-result v7

    .line 972
    if-eqz v7, :cond_38

    .line 973
    .line 974
    const/4 v7, 0x0

    .line 975
    invoke-static {v7, v6, v2, v0}, Ly0/h;->d(Ljava/lang/String;Ljava/util/regex/Matcher;Lr/o;Ljava/util/ArrayList;)Ly0/c;

    .line 976
    .line 977
    .line 978
    move-result-object v7

    .line 979
    goto :goto_1d

    .line 980
    :cond_38
    const/4 v7, 0x0

    .line 981
    invoke-virtual {v2, v1}, Lr/o;->i(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 982
    .line 983
    .line 984
    move-result-object v1

    .line 985
    if-nez v1, :cond_39

    .line 986
    .line 987
    goto :goto_1d

    .line 988
    :cond_39
    invoke-virtual {v5, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 989
    .line 990
    .line 991
    move-result-object v1

    .line 992
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->matches()Z

    .line 993
    .line 994
    .line 995
    move-result v5

    .line 996
    if-eqz v5, :cond_3a

    .line 997
    .line 998
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object v4

    .line 1002
    invoke-static {v4, v1, v2, v0}, Ly0/h;->d(Ljava/lang/String;Ljava/util/regex/Matcher;Lr/o;Ljava/util/ArrayList;)Ly0/c;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v7

    .line 1006
    :cond_3a
    :goto_1d
    if-eqz v7, :cond_33

    .line 1007
    .line 1008
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1009
    .line 1010
    .line 1011
    goto :goto_1c

    .line 1012
    :cond_3b
    new-instance v0, LC/p;

    .line 1013
    .line 1014
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 1015
    .line 1016
    .line 1017
    new-instance v1, Ljava/util/ArrayList;

    .line 1018
    .line 1019
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1020
    .line 1021
    .line 1022
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    iput-object v1, v0, LC/p;->j:Ljava/lang/Object;

    .line 1027
    .line 1028
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1029
    .line 1030
    .line 1031
    move-result v1

    .line 1032
    const/4 v5, 0x2

    .line 1033
    mul-int/2addr v1, v5

    .line 1034
    new-array v1, v1, [J

    .line 1035
    .line 1036
    iput-object v1, v0, LC/p;->k:Ljava/lang/Object;

    .line 1037
    .line 1038
    const/4 v4, 0x0

    .line 1039
    :goto_1e
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 1040
    .line 1041
    .line 1042
    move-result v1

    .line 1043
    if-ge v4, v1, :cond_3c

    .line 1044
    .line 1045
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v1

    .line 1049
    check-cast v1, Ly0/c;

    .line 1050
    .line 1051
    mul-int/lit8 v2, v4, 0x2

    .line 1052
    .line 1053
    iget-object v5, v0, LC/p;->k:Ljava/lang/Object;

    .line 1054
    .line 1055
    check-cast v5, [J

    .line 1056
    .line 1057
    iget-wide v6, v1, Ly0/c;->b:J

    .line 1058
    .line 1059
    aput-wide v6, v5, v2

    .line 1060
    .line 1061
    const/16 v17, 0x1

    .line 1062
    .line 1063
    add-int/lit8 v2, v2, 0x1

    .line 1064
    .line 1065
    iget-wide v6, v1, Ly0/c;->c:J

    .line 1066
    .line 1067
    aput-wide v6, v5, v2

    .line 1068
    .line 1069
    add-int/lit8 v4, v4, 0x1

    .line 1070
    .line 1071
    goto :goto_1e

    .line 1072
    :cond_3c
    iget-object v1, v0, LC/p;->k:Ljava/lang/Object;

    .line 1073
    .line 1074
    check-cast v1, [J

    .line 1075
    .line 1076
    array-length v2, v1

    .line 1077
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 1078
    .line 1079
    .line 1080
    move-result-object v1

    .line 1081
    iput-object v1, v0, LC/p;->l:Ljava/lang/Object;

    .line 1082
    .line 1083
    invoke-static {v1}, Ljava/util/Arrays;->sort([J)V

    .line 1084
    .line 1085
    .line 1086
    move-object/from16 v1, p4

    .line 1087
    .line 1088
    move-object/from16 v2, p5

    .line 1089
    .line 1090
    invoke-static {v0, v1, v2}, Le1/d;->L(Lq0/d;Lq0/k;Lr/c;)V

    .line 1091
    .line 1092
    .line 1093
    return-void

    .line 1094
    :catch_0
    move-exception v0

    .line 1095
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 1096
    .line 1097
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 1098
    .line 1099
    .line 1100
    throw v1

    :sswitch_data_0
    .sparse-switch
        0x25 -> :sswitch_2
        0xca8 -> :sswitch_1
        0xe08 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public g(Ljava/nio/ByteBuffer;Lc1/f;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ll1/i;

    .line 4
    .line 5
    iget-object v1, v0, Ll1/i;->c:Ll1/p;

    .line 6
    .line 7
    invoke-interface {v1, p1}, Ll1/p;->e(Ljava/nio/ByteBuffer;)Ll1/n;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :try_start_0
    iget-object v2, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Ll1/o;

    .line 14
    .line 15
    new-instance v3, Lk1/k;

    .line 16
    .line 17
    const/4 v4, 0x1

    .line 18
    invoke-direct {v3, v4, p0, p2}, Lk1/k;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {v2, p1, v3}, Ll1/o;->j(Ll1/n;Lk1/k;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catch_0
    move-exception p1

    .line 26
    iget-object v0, v0, Ll1/i;->b:Ljava/lang/String;

    .line 27
    .line 28
    const-string v2, "MethodChannel#"

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "Failed to handle method call"

    .line 35
    .line 36
    invoke-static {v0, v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-interface {v1, v0, p1}, Ll1/p;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/nio/ByteBuffer;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p2, p1}, Lc1/f;->a(Ljava/nio/ByteBuffer;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public h()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public i()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr/o;

    .line 4
    .line 5
    sget-object v1, Lr/w;->f:[B

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    array-length v2, v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lr/o;->E([BI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public j()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 3
    .line 4
    iput-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 5
    .line 6
    return-void
.end method

.method public k(JLr/o;)V
    .locals 4

    .line 1
    invoke-virtual {p3}, Lr/o;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p3}, Lr/o;->h()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p3}, Lr/o;->h()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-virtual {p3}, Lr/o;->u()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/16 v3, 0x1b2

    .line 23
    .line 24
    if-ne v0, v3, :cond_1

    .line 25
    .line 26
    const v0, 0x47413934

    .line 27
    .line 28
    .line 29
    if-ne v1, v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    if-ne v2, v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, [LT/I;

    .line 37
    .line 38
    invoke-static {p1, p2, p3, v0}, LT/b;->g(JLr/o;[LT/I;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
.end method

.method public l(LT/q;Lz0/E;)V
    .locals 9

    .line 1
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, [LT/I;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    array-length v3, v0

    .line 8
    if-ge v2, v3, :cond_2

    .line 9
    .line 10
    invoke-virtual {p2}, Lz0/E;->a()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 14
    .line 15
    .line 16
    iget v3, p2, Lz0/E;->d:I

    .line 17
    .line 18
    const/4 v4, 0x3

    .line 19
    invoke-interface {p1, v3, v4}, LT/q;->E(II)LT/I;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iget-object v4, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v4, Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lo/n;

    .line 32
    .line 33
    iget-object v5, v4, Lo/n;->n:Ljava/lang/String;

    .line 34
    .line 35
    const-string v6, "application/cea-608"

    .line 36
    .line 37
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-nez v6, :cond_1

    .line 42
    .line 43
    const-string v6, "application/cea-708"

    .line 44
    .line 45
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    move v6, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    :goto_1
    const/4 v6, 0x1

    .line 55
    :goto_2
    new-instance v7, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v8, "Invalid closed caption MIME type provided: "

    .line 58
    .line 59
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-static {v7, v6}, Lr/k;->b(Ljava/lang/String;Z)V

    .line 70
    .line 71
    .line 72
    new-instance v6, Lo/m;

    .line 73
    .line 74
    invoke-direct {v6}, Lo/m;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 78
    .line 79
    .line 80
    iget-object v7, p2, Lz0/E;->e:Ljava/lang/String;

    .line 81
    .line 82
    iput-object v7, v6, Lo/m;->a:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    iput-object v5, v6, Lo/m;->m:Ljava/lang/String;

    .line 89
    .line 90
    iget v5, v4, Lo/n;->e:I

    .line 91
    .line 92
    iput v5, v6, Lo/m;->e:I

    .line 93
    .line 94
    iget-object v5, v4, Lo/n;->d:Ljava/lang/String;

    .line 95
    .line 96
    iput-object v5, v6, Lo/m;->d:Ljava/lang/String;

    .line 97
    .line 98
    iget v5, v4, Lo/n;->H:I

    .line 99
    .line 100
    iput v5, v6, Lo/m;->G:I

    .line 101
    .line 102
    iget-object v4, v4, Lo/n;->q:Ljava/util/List;

    .line 103
    .line 104
    iput-object v4, v6, Lo/m;->p:Ljava/util/List;

    .line 105
    .line 106
    invoke-static {v6, v3}, LB/z;->p(Lo/m;LT/I;)V

    .line 107
    .line 108
    .line 109
    aput-object v3, v0, v2

    .line 110
    .line 111
    add-int/lit8 v2, v2, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_2
    return-void
.end method

.method public declared-synchronized m()Ljava/util/Map;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 3
    .line 4
    check-cast v0, Ljava/util/Map;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    iget-object v1, p0, Ll1/n;->j:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    iget-object v0, p0, Ll1/n;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    monitor-exit p0

    .line 31
    return-object v0

    .line 32
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw v0
.end method
