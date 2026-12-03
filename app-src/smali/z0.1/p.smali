.class public final Lz0/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz0/h;


# instance fields
.field public final a:LC/p;

.field public final b:Z

.field public final c:Z

.field public final d:Lv/G;

.field public final e:Lv/G;

.field public final f:Lv/G;

.field public g:J

.field public final h:[Z

.field public i:Ljava/lang/String;

.field public j:LT/I;

.field public k:Lz0/o;

.field public l:Z

.field public m:J

.field public n:Z

.field public final o:Lr/o;


# direct methods
.method public constructor <init>(LC/p;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz0/p;->a:LC/p;

    .line 5
    .line 6
    iput-boolean p2, p0, Lz0/p;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lz0/p;->c:Z

    .line 9
    .line 10
    const/4 p1, 0x3

    .line 11
    new-array p1, p1, [Z

    .line 12
    .line 13
    iput-object p1, p0, Lz0/p;->h:[Z

    .line 14
    .line 15
    new-instance p1, Lv/G;

    .line 16
    .line 17
    const/4 p2, 0x7

    .line 18
    invoke-direct {p1, p2}, Lv/G;-><init>(I)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lz0/p;->d:Lv/G;

    .line 22
    .line 23
    new-instance p1, Lv/G;

    .line 24
    .line 25
    const/16 p2, 0x8

    .line 26
    .line 27
    invoke-direct {p1, p2}, Lv/G;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lz0/p;->e:Lv/G;

    .line 31
    .line 32
    new-instance p1, Lv/G;

    .line 33
    .line 34
    const/4 p2, 0x6

    .line 35
    invoke-direct {p1, p2}, Lv/G;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lz0/p;->f:Lv/G;

    .line 39
    .line 40
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    iput-wide p1, p0, Lz0/p;->m:J

    .line 46
    .line 47
    new-instance p1, Lr/o;

    .line 48
    .line 49
    invoke-direct {p1}, Lr/o;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lz0/p;->o:Lr/o;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lz0/p;->g:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lz0/p;->n:Z

    .line 7
    .line 8
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    iput-wide v1, p0, Lz0/p;->m:J

    .line 14
    .line 15
    iget-object v1, p0, Lz0/p;->h:[Z

    .line 16
    .line 17
    invoke-static {v1}, Ls/o;->a([Z)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lz0/p;->d:Lv/G;

    .line 21
    .line 22
    invoke-virtual {v1}, Lv/G;->d()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lz0/p;->e:Lv/G;

    .line 26
    .line 27
    invoke-virtual {v1}, Lv/G;->d()V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lz0/p;->f:Lv/G;

    .line 31
    .line 32
    invoke-virtual {v1}, Lv/G;->d()V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lz0/p;->a:LC/p;

    .line 36
    .line 37
    iget-object v1, v1, LC/p;->l:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ls/r;

    .line 40
    .line 41
    invoke-virtual {v1, v0}, Ls/r;->b(I)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lz0/p;->k:Lz0/o;

    .line 45
    .line 46
    if-eqz v1, :cond_0

    .line 47
    .line 48
    iput-boolean v0, v1, Lz0/o;->k:Z

    .line 49
    .line 50
    iput-boolean v0, v1, Lz0/o;->o:Z

    .line 51
    .line 52
    iget-object v1, v1, Lz0/o;->n:Lz0/n;

    .line 53
    .line 54
    iput-boolean v0, v1, Lz0/n;->b:Z

    .line 55
    .line 56
    iput-boolean v0, v1, Lz0/n;->a:Z

    .line 57
    .line 58
    :cond_0
    return-void
.end method

.method public final b([BII)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-boolean v4, v0, Lz0/p;->l:Z

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    iget-object v4, v0, Lz0/p;->k:Lz0/o;

    .line 14
    .line 15
    iget-boolean v4, v4, Lz0/o;->c:Z

    .line 16
    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    :cond_0
    iget-object v4, v0, Lz0/p;->d:Lv/G;

    .line 20
    .line 21
    invoke-virtual {v4, v1, v2, v3}, Lv/G;->a([BII)V

    .line 22
    .line 23
    .line 24
    iget-object v4, v0, Lz0/p;->e:Lv/G;

    .line 25
    .line 26
    invoke-virtual {v4, v1, v2, v3}, Lv/G;->a([BII)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object v4, v0, Lz0/p;->f:Lv/G;

    .line 30
    .line 31
    invoke-virtual {v4, v1, v2, v3}, Lv/G;->a([BII)V

    .line 32
    .line 33
    .line 34
    iget-object v4, v0, Lz0/p;->k:Lz0/o;

    .line 35
    .line 36
    iget-object v5, v4, Lz0/o;->e:Landroid/util/SparseArray;

    .line 37
    .line 38
    iget-object v6, v4, Lz0/o;->f:LT/K;

    .line 39
    .line 40
    iget-boolean v7, v4, Lz0/o;->k:Z

    .line 41
    .line 42
    if-nez v7, :cond_2

    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_2
    sub-int/2addr v3, v2

    .line 47
    iget-object v7, v4, Lz0/o;->g:[B

    .line 48
    .line 49
    array-length v8, v7

    .line 50
    iget v9, v4, Lz0/o;->h:I

    .line 51
    .line 52
    add-int/2addr v9, v3

    .line 53
    const/4 v10, 0x2

    .line 54
    if-ge v8, v9, :cond_3

    .line 55
    .line 56
    mul-int/2addr v9, v10

    .line 57
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    iput-object v7, v4, Lz0/o;->g:[B

    .line 62
    .line 63
    :cond_3
    iget-object v7, v4, Lz0/o;->g:[B

    .line 64
    .line 65
    iget v8, v4, Lz0/o;->h:I

    .line 66
    .line 67
    invoke-static {v1, v2, v7, v8, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 68
    .line 69
    .line 70
    iget v1, v4, Lz0/o;->h:I

    .line 71
    .line 72
    add-int/2addr v1, v3

    .line 73
    iput v1, v4, Lz0/o;->h:I

    .line 74
    .line 75
    iget-object v2, v4, Lz0/o;->g:[B

    .line 76
    .line 77
    iput-object v2, v6, LT/K;->b:[B

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    iput v2, v6, LT/K;->d:I

    .line 81
    .line 82
    iput v1, v6, LT/K;->c:I

    .line 83
    .line 84
    iput v2, v6, LT/K;->e:I

    .line 85
    .line 86
    invoke-virtual {v6}, LT/K;->a()V

    .line 87
    .line 88
    .line 89
    const/16 v1, 0x8

    .line 90
    .line 91
    invoke-virtual {v6, v1}, LT/K;->d(I)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_4

    .line 96
    .line 97
    goto/16 :goto_6

    .line 98
    .line 99
    :cond_4
    invoke-virtual {v6}, LT/K;->s()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6, v10}, LT/K;->i(I)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    const/4 v3, 0x5

    .line 107
    invoke-virtual {v6, v3}, LT/K;->t(I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6}, LT/K;->e()Z

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_5

    .line 115
    .line 116
    goto/16 :goto_6

    .line 117
    .line 118
    :cond_5
    invoke-virtual {v6}, LT/K;->m()I

    .line 119
    .line 120
    .line 121
    invoke-virtual {v6}, LT/K;->e()Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-nez v7, :cond_6

    .line 126
    .line 127
    goto/16 :goto_6

    .line 128
    .line 129
    :cond_6
    invoke-virtual {v6}, LT/K;->m()I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    iget-boolean v8, v4, Lz0/o;->c:Z

    .line 134
    .line 135
    const/4 v9, 0x1

    .line 136
    if-nez v8, :cond_7

    .line 137
    .line 138
    iput-boolean v2, v4, Lz0/o;->k:Z

    .line 139
    .line 140
    iget-object v1, v4, Lz0/o;->n:Lz0/n;

    .line 141
    .line 142
    iput v7, v1, Lz0/n;->e:I

    .line 143
    .line 144
    iput-boolean v9, v1, Lz0/n;->b:Z

    .line 145
    .line 146
    return-void

    .line 147
    :cond_7
    invoke-virtual {v6}, LT/K;->e()Z

    .line 148
    .line 149
    .line 150
    move-result v8

    .line 151
    if-nez v8, :cond_8

    .line 152
    .line 153
    goto/16 :goto_6

    .line 154
    .line 155
    :cond_8
    invoke-virtual {v6}, LT/K;->m()I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 160
    .line 161
    .line 162
    move-result v11

    .line 163
    if-gez v11, :cond_9

    .line 164
    .line 165
    iput-boolean v2, v4, Lz0/o;->k:Z

    .line 166
    .line 167
    return-void

    .line 168
    :cond_9
    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    check-cast v5, Ls/m;

    .line 173
    .line 174
    iget-object v11, v4, Lz0/o;->d:Landroid/util/SparseArray;

    .line 175
    .line 176
    iget v12, v5, Ls/m;->a:I

    .line 177
    .line 178
    iget-boolean v5, v5, Ls/m;->b:Z

    .line 179
    .line 180
    invoke-virtual {v11, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v11

    .line 184
    check-cast v11, Ls/n;

    .line 185
    .line 186
    iget-boolean v12, v11, Ls/n;->j:Z

    .line 187
    .line 188
    iget v13, v11, Ls/n;->n:I

    .line 189
    .line 190
    iget v14, v11, Ls/n;->l:I

    .line 191
    .line 192
    if-eqz v12, :cond_b

    .line 193
    .line 194
    invoke-virtual {v6, v10}, LT/K;->d(I)Z

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    if-nez v12, :cond_a

    .line 199
    .line 200
    goto/16 :goto_6

    .line 201
    .line 202
    :cond_a
    invoke-virtual {v6, v10}, LT/K;->t(I)V

    .line 203
    .line 204
    .line 205
    :cond_b
    invoke-virtual {v6, v14}, LT/K;->d(I)Z

    .line 206
    .line 207
    .line 208
    move-result v10

    .line 209
    if-nez v10, :cond_c

    .line 210
    .line 211
    goto/16 :goto_6

    .line 212
    .line 213
    :cond_c
    invoke-virtual {v6, v14}, LT/K;->i(I)I

    .line 214
    .line 215
    .line 216
    move-result v10

    .line 217
    iget-boolean v12, v11, Ls/n;->k:Z

    .line 218
    .line 219
    if-nez v12, :cond_10

    .line 220
    .line 221
    invoke-virtual {v6, v9}, LT/K;->d(I)Z

    .line 222
    .line 223
    .line 224
    move-result v12

    .line 225
    if-nez v12, :cond_d

    .line 226
    .line 227
    goto/16 :goto_6

    .line 228
    .line 229
    :cond_d
    invoke-virtual {v6}, LT/K;->h()Z

    .line 230
    .line 231
    .line 232
    move-result v12

    .line 233
    if-eqz v12, :cond_f

    .line 234
    .line 235
    invoke-virtual {v6, v9}, LT/K;->d(I)Z

    .line 236
    .line 237
    .line 238
    move-result v14

    .line 239
    if-nez v14, :cond_e

    .line 240
    .line 241
    goto/16 :goto_6

    .line 242
    .line 243
    :cond_e
    invoke-virtual {v6}, LT/K;->h()Z

    .line 244
    .line 245
    .line 246
    move-result v14

    .line 247
    move v15, v9

    .line 248
    goto :goto_1

    .line 249
    :cond_f
    move v14, v2

    .line 250
    :goto_0
    move v15, v14

    .line 251
    goto :goto_1

    .line 252
    :cond_10
    move v12, v2

    .line 253
    move v14, v12

    .line 254
    goto :goto_0

    .line 255
    :goto_1
    iget v2, v4, Lz0/o;->i:I

    .line 256
    .line 257
    if-ne v2, v3, :cond_11

    .line 258
    .line 259
    move v2, v9

    .line 260
    goto :goto_2

    .line 261
    :cond_11
    const/4 v2, 0x0

    .line 262
    :goto_2
    if-eqz v2, :cond_13

    .line 263
    .line 264
    invoke-virtual {v6}, LT/K;->e()Z

    .line 265
    .line 266
    .line 267
    move-result v3

    .line 268
    if-nez v3, :cond_12

    .line 269
    .line 270
    goto :goto_6

    .line 271
    :cond_12
    invoke-virtual {v6}, LT/K;->m()I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    goto :goto_3

    .line 276
    :cond_13
    const/4 v3, 0x0

    .line 277
    :goto_3
    iget v9, v11, Ls/n;->m:I

    .line 278
    .line 279
    if-nez v9, :cond_17

    .line 280
    .line 281
    invoke-virtual {v6, v13}, LT/K;->d(I)Z

    .line 282
    .line 283
    .line 284
    move-result v9

    .line 285
    if-nez v9, :cond_14

    .line 286
    .line 287
    goto :goto_6

    .line 288
    :cond_14
    invoke-virtual {v6, v13}, LT/K;->i(I)I

    .line 289
    .line 290
    .line 291
    move-result v9

    .line 292
    if-eqz v5, :cond_16

    .line 293
    .line 294
    if-nez v12, :cond_16

    .line 295
    .line 296
    invoke-virtual {v6}, LT/K;->e()Z

    .line 297
    .line 298
    .line 299
    move-result v5

    .line 300
    if-nez v5, :cond_15

    .line 301
    .line 302
    goto :goto_6

    .line 303
    :cond_15
    invoke-virtual {v6}, LT/K;->n()I

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    :goto_4
    const/4 v6, 0x0

    .line 308
    :goto_5
    const/4 v13, 0x0

    .line 309
    goto :goto_8

    .line 310
    :cond_16
    const/4 v5, 0x0

    .line 311
    goto :goto_4

    .line 312
    :cond_17
    const/4 v13, 0x1

    .line 313
    if-ne v9, v13, :cond_1b

    .line 314
    .line 315
    iget-boolean v9, v11, Ls/n;->o:Z

    .line 316
    .line 317
    if-nez v9, :cond_1b

    .line 318
    .line 319
    invoke-virtual {v6}, LT/K;->e()Z

    .line 320
    .line 321
    .line 322
    move-result v9

    .line 323
    if-nez v9, :cond_18

    .line 324
    .line 325
    goto :goto_6

    .line 326
    :cond_18
    invoke-virtual {v6}, LT/K;->n()I

    .line 327
    .line 328
    .line 329
    move-result v9

    .line 330
    if-eqz v5, :cond_1a

    .line 331
    .line 332
    if-nez v12, :cond_1a

    .line 333
    .line 334
    invoke-virtual {v6}, LT/K;->e()Z

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-nez v5, :cond_19

    .line 339
    .line 340
    :goto_6
    return-void

    .line 341
    :cond_19
    invoke-virtual {v6}, LT/K;->n()I

    .line 342
    .line 343
    .line 344
    move-result v5

    .line 345
    move v6, v5

    .line 346
    move v13, v9

    .line 347
    const/4 v5, 0x0

    .line 348
    :goto_7
    const/4 v9, 0x0

    .line 349
    goto :goto_8

    .line 350
    :cond_1a
    move v13, v9

    .line 351
    const/4 v5, 0x0

    .line 352
    const/4 v6, 0x0

    .line 353
    goto :goto_7

    .line 354
    :cond_1b
    const/4 v5, 0x0

    .line 355
    const/4 v6, 0x0

    .line 356
    const/4 v9, 0x0

    .line 357
    goto :goto_5

    .line 358
    :goto_8
    iget-object v0, v4, Lz0/o;->n:Lz0/n;

    .line 359
    .line 360
    iput-object v11, v0, Lz0/n;->c:Ls/n;

    .line 361
    .line 362
    iput v1, v0, Lz0/n;->d:I

    .line 363
    .line 364
    iput v7, v0, Lz0/n;->e:I

    .line 365
    .line 366
    iput v10, v0, Lz0/n;->f:I

    .line 367
    .line 368
    iput v8, v0, Lz0/n;->g:I

    .line 369
    .line 370
    iput-boolean v12, v0, Lz0/n;->h:Z

    .line 371
    .line 372
    iput-boolean v15, v0, Lz0/n;->i:Z

    .line 373
    .line 374
    iput-boolean v14, v0, Lz0/n;->j:Z

    .line 375
    .line 376
    iput-boolean v2, v0, Lz0/n;->k:Z

    .line 377
    .line 378
    iput v3, v0, Lz0/n;->l:I

    .line 379
    .line 380
    iput v9, v0, Lz0/n;->m:I

    .line 381
    .line 382
    iput v5, v0, Lz0/n;->n:I

    .line 383
    .line 384
    iput v13, v0, Lz0/n;->o:I

    .line 385
    .line 386
    iput v6, v0, Lz0/n;->p:I

    .line 387
    .line 388
    const/4 v13, 0x1

    .line 389
    iput-boolean v13, v0, Lz0/n;->a:Z

    .line 390
    .line 391
    iput-boolean v13, v0, Lz0/n;->b:Z

    .line 392
    .line 393
    const/4 v0, 0x0

    .line 394
    iput-boolean v0, v4, Lz0/o;->k:Z

    .line 395
    .line 396
    return-void
.end method

.method public final c(Lr/o;)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lz0/p;->j:LT/I;

    .line 6
    .line 7
    invoke-static {v2}, Lr/k;->h(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    sget v2, Lr/w;->a:I

    .line 11
    .line 12
    iget v2, v1, Lr/o;->b:I

    .line 13
    .line 14
    iget v3, v1, Lr/o;->c:I

    .line 15
    .line 16
    iget-object v4, v1, Lr/o;->a:[B

    .line 17
    .line 18
    iget-wide v5, v0, Lz0/p;->g:J

    .line 19
    .line 20
    invoke-virtual {v1}, Lr/o;->a()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    int-to-long v7, v7

    .line 25
    add-long/2addr v5, v7

    .line 26
    iput-wide v5, v0, Lz0/p;->g:J

    .line 27
    .line 28
    iget-object v5, v0, Lz0/p;->j:LT/I;

    .line 29
    .line 30
    invoke-virtual {v1}, Lr/o;->a()I

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    const/4 v7, 0x0

    .line 35
    invoke-interface {v5, v1, v6, v7}, LT/I;->c(Lr/o;II)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v1, v0, Lz0/p;->h:[Z

    .line 39
    .line 40
    invoke-static {v4, v2, v3, v1}, Ls/o;->b([BII[Z)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-ne v1, v3, :cond_0

    .line 45
    .line 46
    invoke-virtual {v0, v4, v2, v3}, Lz0/p;->b([BII)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    add-int/lit8 v5, v1, 0x3

    .line 51
    .line 52
    aget-byte v6, v4, v5

    .line 53
    .line 54
    and-int/lit8 v6, v6, 0x1f

    .line 55
    .line 56
    sub-int v8, v1, v2

    .line 57
    .line 58
    if-lez v8, :cond_1

    .line 59
    .line 60
    invoke-virtual {v0, v4, v2, v1}, Lz0/p;->b([BII)V

    .line 61
    .line 62
    .line 63
    :cond_1
    sub-int v1, v3, v1

    .line 64
    .line 65
    iget-wide v9, v0, Lz0/p;->g:J

    .line 66
    .line 67
    int-to-long v11, v1

    .line 68
    sub-long/2addr v9, v11

    .line 69
    if-gez v8, :cond_2

    .line 70
    .line 71
    neg-int v2, v8

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move v2, v7

    .line 74
    :goto_1
    iget-wide v11, v0, Lz0/p;->m:J

    .line 75
    .line 76
    iget-object v8, v0, Lz0/p;->a:LC/p;

    .line 77
    .line 78
    iget-object v8, v8, LC/p;->l:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v8, Ls/r;

    .line 81
    .line 82
    iget-boolean v13, v0, Lz0/p;->l:Z

    .line 83
    .line 84
    iget-object v15, v0, Lz0/p;->d:Lv/G;

    .line 85
    .line 86
    iget-object v7, v0, Lz0/p;->e:Lv/G;

    .line 87
    .line 88
    if-eqz v13, :cond_4

    .line 89
    .line 90
    iget-object v13, v0, Lz0/p;->k:Lz0/o;

    .line 91
    .line 92
    iget-boolean v13, v13, Lz0/o;->c:Z

    .line 93
    .line 94
    if-eqz v13, :cond_3

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_3
    move/from16 v16, v1

    .line 98
    .line 99
    move/from16 v17, v3

    .line 100
    .line 101
    move-object/from16 v18, v4

    .line 102
    .line 103
    move/from16 v19, v5

    .line 104
    .line 105
    move/from16 v22, v6

    .line 106
    .line 107
    move-wide/from16 v20, v9

    .line 108
    .line 109
    goto/16 :goto_5

    .line 110
    .line 111
    :cond_4
    :goto_2
    invoke-virtual {v15, v2}, Lv/G;->b(I)Z

    .line 112
    .line 113
    .line 114
    invoke-virtual {v7, v2}, Lv/G;->b(I)Z

    .line 115
    .line 116
    .line 117
    iget-boolean v13, v0, Lz0/p;->l:Z

    .line 118
    .line 119
    if-nez v13, :cond_6

    .line 120
    .line 121
    iget-boolean v13, v15, Lv/G;->c:Z

    .line 122
    .line 123
    if-eqz v13, :cond_3

    .line 124
    .line 125
    iget-boolean v13, v7, Lv/G;->c:Z

    .line 126
    .line 127
    if-eqz v13, :cond_3

    .line 128
    .line 129
    new-instance v13, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v14, v15, Lv/G;->e:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v14, [B

    .line 137
    .line 138
    move/from16 v16, v1

    .line 139
    .line 140
    iget v1, v15, Lv/G;->d:I

    .line 141
    .line 142
    invoke-static {v14, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    iget-object v1, v7, Lv/G;->e:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v1, [B

    .line 152
    .line 153
    iget v14, v7, Lv/G;->d:I

    .line 154
    .line 155
    invoke-static {v1, v14}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    iget-object v1, v15, Lv/G;->e:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v1, [B

    .line 165
    .line 166
    iget v14, v15, Lv/G;->d:I

    .line 167
    .line 168
    move/from16 v17, v3

    .line 169
    .line 170
    const/4 v3, 0x3

    .line 171
    invoke-static {v1, v3, v14}, Ls/o;->i([BII)Ls/n;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    iget v3, v1, Ls/n;->s:I

    .line 176
    .line 177
    iget-object v14, v7, Lv/G;->e:Ljava/lang/Object;

    .line 178
    .line 179
    check-cast v14, [B

    .line 180
    .line 181
    move-object/from16 v18, v4

    .line 182
    .line 183
    iget v4, v7, Lv/G;->d:I

    .line 184
    .line 185
    move/from16 v19, v5

    .line 186
    .line 187
    new-instance v5, LT/K;

    .line 188
    .line 189
    move-wide/from16 v20, v9

    .line 190
    .line 191
    const/4 v9, 0x4

    .line 192
    invoke-direct {v5, v14, v9, v4}, LT/K;-><init>([BII)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5}, LT/K;->m()I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    invoke-virtual {v5}, LT/K;->m()I

    .line 200
    .line 201
    .line 202
    move-result v9

    .line 203
    invoke-virtual {v5}, LT/K;->s()V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v5}, LT/K;->h()Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    new-instance v10, Ls/m;

    .line 211
    .line 212
    invoke-direct {v10, v4, v9, v5}, Ls/m;-><init>(IIZ)V

    .line 213
    .line 214
    .line 215
    iget v5, v1, Ls/n;->a:I

    .line 216
    .line 217
    iget v9, v1, Ls/n;->b:I

    .line 218
    .line 219
    iget v14, v1, Ls/n;->c:I

    .line 220
    .line 221
    invoke-static {v5, v9, v14}, Lr/a;->a(III)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    iget-object v9, v0, Lz0/p;->j:LT/I;

    .line 226
    .line 227
    new-instance v14, Lo/m;

    .line 228
    .line 229
    invoke-direct {v14}, Lo/m;-><init>()V

    .line 230
    .line 231
    .line 232
    move/from16 v22, v6

    .line 233
    .line 234
    iget-object v6, v0, Lz0/p;->i:Ljava/lang/String;

    .line 235
    .line 236
    iput-object v6, v14, Lo/m;->a:Ljava/lang/String;

    .line 237
    .line 238
    const-string v6, "video/avc"

    .line 239
    .line 240
    invoke-static {v6}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    iput-object v6, v14, Lo/m;->m:Ljava/lang/String;

    .line 245
    .line 246
    iput-object v5, v14, Lo/m;->j:Ljava/lang/String;

    .line 247
    .line 248
    iget v5, v1, Ls/n;->e:I

    .line 249
    .line 250
    iput v5, v14, Lo/m;->t:I

    .line 251
    .line 252
    iget v5, v1, Ls/n;->f:I

    .line 253
    .line 254
    iput v5, v14, Lo/m;->u:I

    .line 255
    .line 256
    iget v5, v1, Ls/n;->p:I

    .line 257
    .line 258
    iget v6, v1, Ls/n;->q:I

    .line 259
    .line 260
    move/from16 v24, v5

    .line 261
    .line 262
    iget v5, v1, Ls/n;->r:I

    .line 263
    .line 264
    move/from16 v26, v5

    .line 265
    .line 266
    iget v5, v1, Ls/n;->h:I

    .line 267
    .line 268
    add-int/lit8 v27, v5, 0x8

    .line 269
    .line 270
    iget v5, v1, Ls/n;->i:I

    .line 271
    .line 272
    add-int/lit8 v28, v5, 0x8

    .line 273
    .line 274
    new-instance v23, Lo/f;

    .line 275
    .line 276
    const/16 v29, 0x0

    .line 277
    .line 278
    move/from16 v25, v6

    .line 279
    .line 280
    invoke-direct/range {v23 .. v29}, Lo/f;-><init>(IIIII[B)V

    .line 281
    .line 282
    .line 283
    move-object/from16 v5, v23

    .line 284
    .line 285
    iput-object v5, v14, Lo/m;->A:Lo/f;

    .line 286
    .line 287
    iget v5, v1, Ls/n;->g:F

    .line 288
    .line 289
    iput v5, v14, Lo/m;->x:F

    .line 290
    .line 291
    iput-object v13, v14, Lo/m;->p:Ljava/util/List;

    .line 292
    .line 293
    iput v3, v14, Lo/m;->o:I

    .line 294
    .line 295
    invoke-static {v14, v9}, LB/z;->p(Lo/m;LT/I;)V

    .line 296
    .line 297
    .line 298
    const/4 v5, 0x1

    .line 299
    iput-boolean v5, v0, Lz0/p;->l:Z

    .line 300
    .line 301
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    if-ltz v3, :cond_5

    .line 305
    .line 306
    const/4 v5, 0x1

    .line 307
    goto :goto_3

    .line 308
    :cond_5
    const/4 v5, 0x0

    .line 309
    :goto_3
    invoke-static {v5}, Lr/k;->g(Z)V

    .line 310
    .line 311
    .line 312
    iput v3, v8, Ls/r;->e:I

    .line 313
    .line 314
    invoke-virtual {v8, v3}, Ls/r;->b(I)V

    .line 315
    .line 316
    .line 317
    iget-object v3, v0, Lz0/p;->k:Lz0/o;

    .line 318
    .line 319
    iget-object v3, v3, Lz0/o;->d:Landroid/util/SparseArray;

    .line 320
    .line 321
    iget v5, v1, Ls/n;->d:I

    .line 322
    .line 323
    invoke-virtual {v3, v5, v1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    iget-object v1, v0, Lz0/p;->k:Lz0/o;

    .line 327
    .line 328
    iget-object v1, v1, Lz0/o;->e:Landroid/util/SparseArray;

    .line 329
    .line 330
    invoke-virtual {v1, v4, v10}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v15}, Lv/G;->d()V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v7}, Lv/G;->d()V

    .line 337
    .line 338
    .line 339
    goto :goto_5

    .line 340
    :cond_6
    move/from16 v16, v1

    .line 341
    .line 342
    move/from16 v17, v3

    .line 343
    .line 344
    move-object/from16 v18, v4

    .line 345
    .line 346
    move/from16 v19, v5

    .line 347
    .line 348
    move/from16 v22, v6

    .line 349
    .line 350
    move-wide/from16 v20, v9

    .line 351
    .line 352
    iget-boolean v1, v15, Lv/G;->c:Z

    .line 353
    .line 354
    if-eqz v1, :cond_8

    .line 355
    .line 356
    iget-object v1, v15, Lv/G;->e:Ljava/lang/Object;

    .line 357
    .line 358
    check-cast v1, [B

    .line 359
    .line 360
    iget v3, v15, Lv/G;->d:I

    .line 361
    .line 362
    const/4 v4, 0x3

    .line 363
    invoke-static {v1, v4, v3}, Ls/o;->i([BII)Ls/n;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    iget v3, v1, Ls/n;->s:I

    .line 368
    .line 369
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 370
    .line 371
    .line 372
    if-ltz v3, :cond_7

    .line 373
    .line 374
    const/4 v4, 0x1

    .line 375
    goto :goto_4

    .line 376
    :cond_7
    const/4 v4, 0x0

    .line 377
    :goto_4
    invoke-static {v4}, Lr/k;->g(Z)V

    .line 378
    .line 379
    .line 380
    iput v3, v8, Ls/r;->e:I

    .line 381
    .line 382
    invoke-virtual {v8, v3}, Ls/r;->b(I)V

    .line 383
    .line 384
    .line 385
    iget-object v3, v0, Lz0/p;->k:Lz0/o;

    .line 386
    .line 387
    iget-object v3, v3, Lz0/o;->d:Landroid/util/SparseArray;

    .line 388
    .line 389
    iget v4, v1, Ls/n;->d:I

    .line 390
    .line 391
    invoke-virtual {v3, v4, v1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v15}, Lv/G;->d()V

    .line 395
    .line 396
    .line 397
    goto :goto_5

    .line 398
    :cond_8
    iget-boolean v1, v7, Lv/G;->c:Z

    .line 399
    .line 400
    if-eqz v1, :cond_9

    .line 401
    .line 402
    iget-object v1, v7, Lv/G;->e:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast v1, [B

    .line 405
    .line 406
    iget v3, v7, Lv/G;->d:I

    .line 407
    .line 408
    new-instance v4, LT/K;

    .line 409
    .line 410
    const/4 v9, 0x4

    .line 411
    invoke-direct {v4, v1, v9, v3}, LT/K;-><init>([BII)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v4}, LT/K;->m()I

    .line 415
    .line 416
    .line 417
    move-result v1

    .line 418
    invoke-virtual {v4}, LT/K;->m()I

    .line 419
    .line 420
    .line 421
    move-result v3

    .line 422
    invoke-virtual {v4}, LT/K;->s()V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4}, LT/K;->h()Z

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    new-instance v5, Ls/m;

    .line 430
    .line 431
    invoke-direct {v5, v1, v3, v4}, Ls/m;-><init>(IIZ)V

    .line 432
    .line 433
    .line 434
    iget-object v3, v0, Lz0/p;->k:Lz0/o;

    .line 435
    .line 436
    iget-object v3, v3, Lz0/o;->e:Landroid/util/SparseArray;

    .line 437
    .line 438
    invoke-virtual {v3, v1, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v7}, Lv/G;->d()V

    .line 442
    .line 443
    .line 444
    :cond_9
    :goto_5
    iget-object v1, v0, Lz0/p;->f:Lv/G;

    .line 445
    .line 446
    invoke-virtual {v1, v2}, Lv/G;->b(I)Z

    .line 447
    .line 448
    .line 449
    move-result v2

    .line 450
    if-eqz v2, :cond_a

    .line 451
    .line 452
    iget-object v2, v1, Lv/G;->e:Ljava/lang/Object;

    .line 453
    .line 454
    check-cast v2, [B

    .line 455
    .line 456
    iget v3, v1, Lv/G;->d:I

    .line 457
    .line 458
    invoke-static {v2, v3}, Ls/o;->k([BI)I

    .line 459
    .line 460
    .line 461
    move-result v2

    .line 462
    iget-object v3, v1, Lv/G;->e:Ljava/lang/Object;

    .line 463
    .line 464
    check-cast v3, [B

    .line 465
    .line 466
    iget-object v4, v0, Lz0/p;->o:Lr/o;

    .line 467
    .line 468
    invoke-virtual {v4, v3, v2}, Lr/o;->E([BI)V

    .line 469
    .line 470
    .line 471
    const/4 v9, 0x4

    .line 472
    invoke-virtual {v4, v9}, Lr/o;->G(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v8, v11, v12, v4}, Ls/r;->a(JLr/o;)V

    .line 476
    .line 477
    .line 478
    :cond_a
    iget-object v2, v0, Lz0/p;->k:Lz0/o;

    .line 479
    .line 480
    iget-boolean v3, v0, Lz0/p;->l:Z

    .line 481
    .line 482
    iget v4, v2, Lz0/o;->i:I

    .line 483
    .line 484
    const/16 v5, 0x9

    .line 485
    .line 486
    if-eq v4, v5, :cond_12

    .line 487
    .line 488
    iget-boolean v4, v2, Lz0/o;->c:Z

    .line 489
    .line 490
    if-eqz v4, :cond_11

    .line 491
    .line 492
    iget-object v4, v2, Lz0/o;->n:Lz0/n;

    .line 493
    .line 494
    iget-object v5, v2, Lz0/o;->m:Lz0/n;

    .line 495
    .line 496
    iget-boolean v6, v4, Lz0/n;->a:Z

    .line 497
    .line 498
    if-nez v6, :cond_b

    .line 499
    .line 500
    goto/16 :goto_6

    .line 501
    .line 502
    :cond_b
    iget-boolean v6, v5, Lz0/n;->a:Z

    .line 503
    .line 504
    if-nez v6, :cond_c

    .line 505
    .line 506
    goto/16 :goto_7

    .line 507
    .line 508
    :cond_c
    iget-object v6, v4, Lz0/n;->c:Ls/n;

    .line 509
    .line 510
    invoke-static {v6}, Lr/k;->h(Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    iget-object v8, v5, Lz0/n;->c:Ls/n;

    .line 514
    .line 515
    invoke-static {v8}, Lr/k;->h(Ljava/lang/Object;)V

    .line 516
    .line 517
    .line 518
    iget v8, v8, Ls/n;->m:I

    .line 519
    .line 520
    iget v9, v4, Lz0/n;->f:I

    .line 521
    .line 522
    iget v10, v5, Lz0/n;->f:I

    .line 523
    .line 524
    if-ne v9, v10, :cond_12

    .line 525
    .line 526
    iget v9, v4, Lz0/n;->g:I

    .line 527
    .line 528
    iget v10, v5, Lz0/n;->g:I

    .line 529
    .line 530
    if-ne v9, v10, :cond_12

    .line 531
    .line 532
    iget-boolean v9, v4, Lz0/n;->h:Z

    .line 533
    .line 534
    iget-boolean v10, v5, Lz0/n;->h:Z

    .line 535
    .line 536
    if-ne v9, v10, :cond_12

    .line 537
    .line 538
    iget-boolean v9, v4, Lz0/n;->i:Z

    .line 539
    .line 540
    if-eqz v9, :cond_d

    .line 541
    .line 542
    iget-boolean v9, v5, Lz0/n;->i:Z

    .line 543
    .line 544
    if-eqz v9, :cond_d

    .line 545
    .line 546
    iget-boolean v9, v4, Lz0/n;->j:Z

    .line 547
    .line 548
    iget-boolean v10, v5, Lz0/n;->j:Z

    .line 549
    .line 550
    if-ne v9, v10, :cond_12

    .line 551
    .line 552
    :cond_d
    iget v9, v4, Lz0/n;->d:I

    .line 553
    .line 554
    iget v10, v5, Lz0/n;->d:I

    .line 555
    .line 556
    if-eq v9, v10, :cond_e

    .line 557
    .line 558
    if-eqz v9, :cond_12

    .line 559
    .line 560
    if-eqz v10, :cond_12

    .line 561
    .line 562
    :cond_e
    iget v6, v6, Ls/n;->m:I

    .line 563
    .line 564
    if-nez v6, :cond_f

    .line 565
    .line 566
    if-nez v8, :cond_f

    .line 567
    .line 568
    iget v9, v4, Lz0/n;->m:I

    .line 569
    .line 570
    iget v10, v5, Lz0/n;->m:I

    .line 571
    .line 572
    if-ne v9, v10, :cond_12

    .line 573
    .line 574
    iget v9, v4, Lz0/n;->n:I

    .line 575
    .line 576
    iget v10, v5, Lz0/n;->n:I

    .line 577
    .line 578
    if-ne v9, v10, :cond_12

    .line 579
    .line 580
    :cond_f
    const/4 v9, 0x1

    .line 581
    if-ne v6, v9, :cond_10

    .line 582
    .line 583
    if-ne v8, v9, :cond_10

    .line 584
    .line 585
    iget v6, v4, Lz0/n;->o:I

    .line 586
    .line 587
    iget v8, v5, Lz0/n;->o:I

    .line 588
    .line 589
    if-ne v6, v8, :cond_12

    .line 590
    .line 591
    iget v6, v4, Lz0/n;->p:I

    .line 592
    .line 593
    iget v8, v5, Lz0/n;->p:I

    .line 594
    .line 595
    if-ne v6, v8, :cond_12

    .line 596
    .line 597
    :cond_10
    iget-boolean v6, v4, Lz0/n;->k:Z

    .line 598
    .line 599
    iget-boolean v8, v5, Lz0/n;->k:Z

    .line 600
    .line 601
    if-ne v6, v8, :cond_12

    .line 602
    .line 603
    if-eqz v6, :cond_11

    .line 604
    .line 605
    iget v4, v4, Lz0/n;->l:I

    .line 606
    .line 607
    iget v5, v5, Lz0/n;->l:I

    .line 608
    .line 609
    if-eq v4, v5, :cond_11

    .line 610
    .line 611
    goto :goto_7

    .line 612
    :cond_11
    :goto_6
    const/4 v3, 0x0

    .line 613
    goto :goto_9

    .line 614
    :cond_12
    :goto_7
    if-eqz v3, :cond_14

    .line 615
    .line 616
    iget-boolean v3, v2, Lz0/o;->o:Z

    .line 617
    .line 618
    if-eqz v3, :cond_14

    .line 619
    .line 620
    iget-wide v3, v2, Lz0/o;->j:J

    .line 621
    .line 622
    sub-long v9, v20, v3

    .line 623
    .line 624
    long-to-int v5, v9

    .line 625
    add-int v13, v16, v5

    .line 626
    .line 627
    iget-wide v9, v2, Lz0/o;->q:J

    .line 628
    .line 629
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    cmp-long v5, v9, v5

    .line 635
    .line 636
    if-nez v5, :cond_13

    .line 637
    .line 638
    goto :goto_8

    .line 639
    :cond_13
    iget-boolean v11, v2, Lz0/o;->r:Z

    .line 640
    .line 641
    iget-wide v5, v2, Lz0/o;->p:J

    .line 642
    .line 643
    sub-long/2addr v3, v5

    .line 644
    long-to-int v12, v3

    .line 645
    iget-object v8, v2, Lz0/o;->a:LT/I;

    .line 646
    .line 647
    const/4 v14, 0x0

    .line 648
    invoke-interface/range {v8 .. v14}, LT/I;->d(JIIILT/H;)V

    .line 649
    .line 650
    .line 651
    :cond_14
    :goto_8
    iget-wide v3, v2, Lz0/o;->j:J

    .line 652
    .line 653
    iput-wide v3, v2, Lz0/o;->p:J

    .line 654
    .line 655
    iget-wide v3, v2, Lz0/o;->l:J

    .line 656
    .line 657
    iput-wide v3, v2, Lz0/o;->q:J

    .line 658
    .line 659
    const/4 v3, 0x0

    .line 660
    iput-boolean v3, v2, Lz0/o;->r:Z

    .line 661
    .line 662
    const/4 v5, 0x1

    .line 663
    iput-boolean v5, v2, Lz0/o;->o:Z

    .line 664
    .line 665
    :goto_9
    invoke-virtual {v2}, Lz0/o;->a()V

    .line 666
    .line 667
    .line 668
    iget-boolean v2, v2, Lz0/o;->r:Z

    .line 669
    .line 670
    if-eqz v2, :cond_15

    .line 671
    .line 672
    iput-boolean v3, v0, Lz0/p;->n:Z

    .line 673
    .line 674
    :cond_15
    iget-wide v2, v0, Lz0/p;->m:J

    .line 675
    .line 676
    iget-boolean v4, v0, Lz0/p;->l:Z

    .line 677
    .line 678
    if-eqz v4, :cond_16

    .line 679
    .line 680
    iget-object v4, v0, Lz0/p;->k:Lz0/o;

    .line 681
    .line 682
    iget-boolean v4, v4, Lz0/o;->c:Z

    .line 683
    .line 684
    if-eqz v4, :cond_17

    .line 685
    .line 686
    :cond_16
    move/from16 v4, v22

    .line 687
    .line 688
    goto :goto_a

    .line 689
    :cond_17
    move/from16 v4, v22

    .line 690
    .line 691
    goto :goto_b

    .line 692
    :goto_a
    invoke-virtual {v15, v4}, Lv/G;->e(I)V

    .line 693
    .line 694
    .line 695
    invoke-virtual {v7, v4}, Lv/G;->e(I)V

    .line 696
    .line 697
    .line 698
    :goto_b
    invoke-virtual {v1, v4}, Lv/G;->e(I)V

    .line 699
    .line 700
    .line 701
    iget-object v1, v0, Lz0/p;->k:Lz0/o;

    .line 702
    .line 703
    iget-boolean v5, v0, Lz0/p;->n:Z

    .line 704
    .line 705
    iput v4, v1, Lz0/o;->i:I

    .line 706
    .line 707
    iput-wide v2, v1, Lz0/o;->l:J

    .line 708
    .line 709
    move-wide/from16 v9, v20

    .line 710
    .line 711
    iput-wide v9, v1, Lz0/o;->j:J

    .line 712
    .line 713
    iput-boolean v5, v1, Lz0/o;->s:Z

    .line 714
    .line 715
    iget-boolean v2, v1, Lz0/o;->b:Z

    .line 716
    .line 717
    const/4 v5, 0x1

    .line 718
    if-eqz v2, :cond_18

    .line 719
    .line 720
    if-eq v4, v5, :cond_1a

    .line 721
    .line 722
    :cond_18
    iget-boolean v2, v1, Lz0/o;->c:Z

    .line 723
    .line 724
    if-eqz v2, :cond_19

    .line 725
    .line 726
    const/4 v2, 0x5

    .line 727
    if-eq v4, v2, :cond_1a

    .line 728
    .line 729
    if-eq v4, v5, :cond_1a

    .line 730
    .line 731
    const/4 v2, 0x2

    .line 732
    if-ne v4, v2, :cond_19

    .line 733
    .line 734
    goto :goto_c

    .line 735
    :cond_19
    const/4 v3, 0x0

    .line 736
    goto :goto_d

    .line 737
    :cond_1a
    :goto_c
    iget-object v2, v1, Lz0/o;->m:Lz0/n;

    .line 738
    .line 739
    iget-object v3, v1, Lz0/o;->n:Lz0/n;

    .line 740
    .line 741
    iput-object v3, v1, Lz0/o;->m:Lz0/n;

    .line 742
    .line 743
    iput-object v2, v1, Lz0/o;->n:Lz0/n;

    .line 744
    .line 745
    const/4 v3, 0x0

    .line 746
    iput-boolean v3, v2, Lz0/n;->b:Z

    .line 747
    .line 748
    iput-boolean v3, v2, Lz0/n;->a:Z

    .line 749
    .line 750
    iput v3, v1, Lz0/o;->h:I

    .line 751
    .line 752
    const/4 v5, 0x1

    .line 753
    iput-boolean v5, v1, Lz0/o;->k:Z

    .line 754
    .line 755
    :goto_d
    move v7, v3

    .line 756
    move/from16 v3, v17

    .line 757
    .line 758
    move-object/from16 v4, v18

    .line 759
    .line 760
    move/from16 v2, v19

    .line 761
    .line 762
    goto/16 :goto_0
.end method

.method public final d(Z)V
    .locals 10

    .line 1
    iget-object v0, p0, Lz0/p;->j:LT/I;

    .line 2
    .line 3
    invoke-static {v0}, Lr/k;->h(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget v0, Lr/w;->a:I

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, Lz0/p;->a:LC/p;

    .line 11
    .line 12
    iget-object p1, p1, LC/p;->l:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p1, Ls/r;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Ls/r;->b(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lz0/p;->k:Lz0/o;

    .line 21
    .line 22
    iget-wide v0, p0, Lz0/p;->g:J

    .line 23
    .line 24
    invoke-virtual {p1}, Lz0/o;->a()V

    .line 25
    .line 26
    .line 27
    iput-wide v0, p1, Lz0/o;->j:J

    .line 28
    .line 29
    iget-wide v3, p1, Lz0/o;->q:J

    .line 30
    .line 31
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    cmp-long v2, v3, v5

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    if-nez v2, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-boolean v5, p1, Lz0/o;->r:Z

    .line 43
    .line 44
    iget-wide v8, p1, Lz0/o;->p:J

    .line 45
    .line 46
    sub-long/2addr v0, v8

    .line 47
    long-to-int v6, v0

    .line 48
    iget-object v2, p1, Lz0/o;->a:LT/I;

    .line 49
    .line 50
    const/4 v8, 0x0

    .line 51
    invoke-interface/range {v2 .. v8}, LT/I;->d(JIIILT/H;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    iput-boolean v7, p1, Lz0/o;->o:Z

    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public final e(JI)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lz0/p;->m:J

    .line 2
    .line 3
    iget-boolean p1, p0, Lz0/p;->n:Z

    .line 4
    .line 5
    and-int/lit8 p2, p3, 0x2

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p2, 0x0

    .line 12
    :goto_0
    or-int/2addr p1, p2

    .line 13
    iput-boolean p1, p0, Lz0/p;->n:Z

    .line 14
    .line 15
    return-void
.end method

.method public final f(LT/q;Lz0/E;)V
    .locals 4

    .line 1
    invoke-virtual {p2}, Lz0/E;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p2, Lz0/E;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lz0/p;->i:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p2}, Lz0/E;->b()V

    .line 12
    .line 13
    .line 14
    iget v0, p2, Lz0/E;->d:I

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-interface {p1, v0, v1}, LT/q;->E(II)LT/I;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lz0/p;->j:LT/I;

    .line 22
    .line 23
    new-instance v1, Lz0/o;

    .line 24
    .line 25
    iget-boolean v2, p0, Lz0/p;->b:Z

    .line 26
    .line 27
    iget-boolean v3, p0, Lz0/p;->c:Z

    .line 28
    .line 29
    invoke-direct {v1, v0, v2, v3}, Lz0/o;-><init>(LT/I;ZZ)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lz0/p;->k:Lz0/o;

    .line 33
    .line 34
    iget-object v0, p0, Lz0/p;->a:LC/p;

    .line 35
    .line 36
    invoke-virtual {v0, p1, p2}, LC/p;->i(LT/q;Lz0/E;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
