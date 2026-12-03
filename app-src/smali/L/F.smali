.class public final synthetic LL/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr/c;
.implements LO/o;
.implements Lr/h;
.implements Lr/g;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LL/F;->j:I

    iput-object p2, p0, LL/F;->k:Ljava/lang/Object;

    iput-object p3, p0, LL/F;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lo/l;)V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    iget-object v2, v1, LL/F;->k:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v2, Lw/c;

    .line 8
    .line 9
    iget-object v3, v1, LL/F;->l:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v3, Lo/J;

    .line 12
    .line 13
    move-object/from16 v4, p1

    .line 14
    .line 15
    check-cast v4, Lw/h;

    .line 16
    .line 17
    iget-object v2, v2, Lw/c;->e:Landroid/util/SparseArray;

    .line 18
    .line 19
    new-instance v10, Landroid/util/SparseArray;

    .line 20
    .line 21
    iget-object v5, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 22
    .line 23
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->size()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-direct {v10, v5}, Landroid/util/SparseArray;-><init>(I)V

    .line 28
    .line 29
    .line 30
    const/4 v11, 0x0

    .line 31
    move v5, v11

    .line 32
    :goto_0
    iget-object v6, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/util/SparseBooleanArray;->size()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    if-ge v5, v6, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0, v5}, Lo/l;->a(I)I

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    check-cast v7, Lw/a;

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, v6, v7}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-object v2, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/util/SparseBooleanArray;->size()I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_1

    .line 69
    .line 70
    goto/16 :goto_37

    .line 71
    .line 72
    :cond_1
    move v2, v11

    .line 73
    :goto_1
    iget-object v5, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 74
    .line 75
    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->size()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    const/4 v12, 0x1

    .line 80
    const/16 v13, 0xb

    .line 81
    .line 82
    if-ge v2, v5, :cond_d

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Lo/l;->a(I)I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-virtual {v10, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    check-cast v6, Lw/a;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    if-nez v5, :cond_6

    .line 98
    .line 99
    iget-object v7, v4, Lw/h;->b:Lw/e;

    .line 100
    .line 101
    monitor-enter v7

    .line 102
    :try_start_0
    iget-object v5, v7, Lw/e;->d:Lw/h;

    .line 103
    .line 104
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    iget-object v5, v7, Lw/e;->e:Lo/O;

    .line 108
    .line 109
    iget-object v8, v6, Lw/a;->b:Lo/O;

    .line 110
    .line 111
    iput-object v8, v7, Lw/e;->e:Lo/O;

    .line 112
    .line 113
    iget-object v8, v7, Lw/e;->c:Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-virtual {v8}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    :cond_2
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    if-eqz v9, :cond_5

    .line 128
    .line 129
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    check-cast v9, Lw/d;

    .line 134
    .line 135
    iget-object v12, v7, Lw/e;->e:Lo/O;

    .line 136
    .line 137
    invoke-virtual {v9, v5, v12}, Lw/d;->b(Lo/O;Lo/O;)Z

    .line 138
    .line 139
    .line 140
    move-result v12

    .line 141
    if-eqz v12, :cond_3

    .line 142
    .line 143
    invoke-virtual {v9, v6}, Lw/d;->a(Lw/a;)Z

    .line 144
    .line 145
    .line 146
    move-result v12

    .line 147
    if-eqz v12, :cond_2

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :catchall_0
    move-exception v0

    .line 151
    goto :goto_4

    .line 152
    :cond_3
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->remove()V

    .line 153
    .line 154
    .line 155
    iget-boolean v12, v9, Lw/d;->e:Z

    .line 156
    .line 157
    if-eqz v12, :cond_2

    .line 158
    .line 159
    iget-object v12, v9, Lw/d;->a:Ljava/lang/String;

    .line 160
    .line 161
    iget-object v13, v7, Lw/e;->f:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v12

    .line 167
    if-eqz v12, :cond_4

    .line 168
    .line 169
    invoke-virtual {v7, v9}, Lw/e;->a(Lw/d;)V

    .line 170
    .line 171
    .line 172
    :cond_4
    iget-object v12, v7, Lw/e;->d:Lw/h;

    .line 173
    .line 174
    iget-object v9, v9, Lw/d;->a:Ljava/lang/String;

    .line 175
    .line 176
    invoke-virtual {v12, v6, v9}, Lw/h;->d(Lw/a;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_5
    invoke-virtual {v7, v6}, Lw/e;->d(Lw/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 181
    .line 182
    .line 183
    monitor-exit v7

    .line 184
    goto :goto_9

    .line 185
    :goto_4
    :try_start_1
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 186
    throw v0

    .line 187
    :cond_6
    if-ne v5, v13, :cond_c

    .line 188
    .line 189
    iget-object v5, v4, Lw/h;->b:Lw/e;

    .line 190
    .line 191
    iget v7, v4, Lw/h;->k:I

    .line 192
    .line 193
    monitor-enter v5

    .line 194
    :try_start_2
    iget-object v8, v5, Lw/e;->d:Lw/h;

    .line 195
    .line 196
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    if-nez v7, :cond_7

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_7
    move v12, v11

    .line 203
    :goto_5
    iget-object v7, v5, Lw/e;->c:Ljava/util/HashMap;

    .line 204
    .line 205
    invoke-virtual {v7}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    :cond_8
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-eqz v8, :cond_b

    .line 218
    .line 219
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v8

    .line 223
    check-cast v8, Lw/d;

    .line 224
    .line 225
    invoke-virtual {v8, v6}, Lw/d;->a(Lw/a;)Z

    .line 226
    .line 227
    .line 228
    move-result v9

    .line 229
    if-eqz v9, :cond_8

    .line 230
    .line 231
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 232
    .line 233
    .line 234
    iget-boolean v9, v8, Lw/d;->e:Z

    .line 235
    .line 236
    if-eqz v9, :cond_8

    .line 237
    .line 238
    iget-object v9, v8, Lw/d;->a:Ljava/lang/String;

    .line 239
    .line 240
    iget-object v13, v5, Lw/e;->f:Ljava/lang/String;

    .line 241
    .line 242
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    if-eqz v12, :cond_9

    .line 247
    .line 248
    if-eqz v9, :cond_9

    .line 249
    .line 250
    iget-boolean v13, v8, Lw/d;->f:Z

    .line 251
    .line 252
    goto :goto_7

    .line 253
    :catchall_1
    move-exception v0

    .line 254
    goto :goto_8

    .line 255
    :cond_9
    :goto_7
    if-eqz v9, :cond_a

    .line 256
    .line 257
    invoke-virtual {v5, v8}, Lw/e;->a(Lw/d;)V

    .line 258
    .line 259
    .line 260
    :cond_a
    iget-object v9, v5, Lw/e;->d:Lw/h;

    .line 261
    .line 262
    iget-object v8, v8, Lw/d;->a:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {v9, v6, v8}, Lw/h;->d(Lw/a;Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    goto :goto_6

    .line 268
    :cond_b
    invoke-virtual {v5, v6}, Lw/e;->d(Lw/a;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 269
    .line 270
    .line 271
    monitor-exit v5

    .line 272
    goto :goto_9

    .line 273
    :goto_8
    :try_start_3
    monitor-exit v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 274
    throw v0

    .line 275
    :cond_c
    iget-object v5, v4, Lw/h;->b:Lw/e;

    .line 276
    .line 277
    invoke-virtual {v5, v6}, Lw/e;->e(Lw/a;)V

    .line 278
    .line 279
    .line 280
    :goto_9
    add-int/lit8 v2, v2, 0x1

    .line 281
    .line 282
    goto/16 :goto_1

    .line 283
    .line 284
    :cond_d
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 285
    .line 286
    .line 287
    move-result-wide v6

    .line 288
    iget-object v2, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 289
    .line 290
    invoke-virtual {v2, v11}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-eqz v2, :cond_e

    .line 295
    .line 296
    invoke-virtual {v10, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    check-cast v2, Lw/a;

    .line 301
    .line 302
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    iget-object v5, v4, Lw/h;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 306
    .line 307
    if-eqz v5, :cond_e

    .line 308
    .line 309
    iget-object v5, v2, Lw/a;->b:Lo/O;

    .line 310
    .line 311
    iget-object v2, v2, Lw/a;->d:LL/C;

    .line 312
    .line 313
    invoke-virtual {v4, v5, v2}, Lw/h;->c(Lo/O;LL/C;)V

    .line 314
    .line 315
    .line 316
    :cond_e
    iget-object v2, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 317
    .line 318
    const/4 v14, 0x2

    .line 319
    invoke-virtual {v2, v14}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 320
    .line 321
    .line 322
    move-result v2

    .line 323
    if-eqz v2, :cond_16

    .line 324
    .line 325
    iget-object v2, v4, Lw/h;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 326
    .line 327
    if-eqz v2, :cond_16

    .line 328
    .line 329
    move-object v2, v3

    .line 330
    check-cast v2, Lv/D;

    .line 331
    .line 332
    invoke-virtual {v2}, Lv/D;->D()V

    .line 333
    .line 334
    .line 335
    iget-object v2, v2, Lv/D;->b0:Lv/b0;

    .line 336
    .line 337
    iget-object v2, v2, Lv/b0;->i:LO/x;

    .line 338
    .line 339
    iget-object v2, v2, LO/x;->d:Lo/V;

    .line 340
    .line 341
    iget-object v2, v2, Lo/V;->a:LS0/I;

    .line 342
    .line 343
    invoke-virtual {v2, v11}, LS0/I;->l(I)LS0/G;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    :goto_a
    invoke-virtual {v2}, LS0/G;->hasNext()Z

    .line 348
    .line 349
    .line 350
    move-result v9

    .line 351
    if-eqz v9, :cond_11

    .line 352
    .line 353
    invoke-virtual {v2}, LS0/G;->next()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v9

    .line 357
    check-cast v9, Lo/U;

    .line 358
    .line 359
    move v13, v11

    .line 360
    :goto_b
    iget v8, v9, Lo/U;->a:I

    .line 361
    .line 362
    if-ge v13, v8, :cond_10

    .line 363
    .line 364
    iget-object v8, v9, Lo/U;->e:[Z

    .line 365
    .line 366
    aget-boolean v8, v8, v13

    .line 367
    .line 368
    if-eqz v8, :cond_f

    .line 369
    .line 370
    iget-object v8, v9, Lo/U;->b:Lo/P;

    .line 371
    .line 372
    iget-object v8, v8, Lo/P;->d:[Lo/n;

    .line 373
    .line 374
    aget-object v8, v8, v13

    .line 375
    .line 376
    iget-object v8, v8, Lo/n;->r:Lo/k;

    .line 377
    .line 378
    if-eqz v8, :cond_f

    .line 379
    .line 380
    goto :goto_c

    .line 381
    :cond_f
    add-int/lit8 v13, v13, 0x1

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :cond_10
    const/16 v13, 0xb

    .line 385
    .line 386
    goto :goto_a

    .line 387
    :cond_11
    const/4 v8, 0x0

    .line 388
    :goto_c
    if-eqz v8, :cond_16

    .line 389
    .line 390
    iget-object v2, v4, Lw/h;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 391
    .line 392
    invoke-static {v2}, Lw/f;->k(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    move v9, v11

    .line 397
    :goto_d
    iget v13, v8, Lo/k;->m:I

    .line 398
    .line 399
    if-ge v9, v13, :cond_15

    .line 400
    .line 401
    iget-object v13, v8, Lo/k;->j:[Lo/j;

    .line 402
    .line 403
    aget-object v13, v13, v9

    .line 404
    .line 405
    iget-object v13, v13, Lo/j;->k:Ljava/util/UUID;

    .line 406
    .line 407
    sget-object v14, Lo/e;->d:Ljava/util/UUID;

    .line 408
    .line 409
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result v14

    .line 413
    if-eqz v14, :cond_12

    .line 414
    .line 415
    const/4 v8, 0x3

    .line 416
    goto :goto_e

    .line 417
    :cond_12
    sget-object v14, Lo/e;->e:Ljava/util/UUID;

    .line 418
    .line 419
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v14

    .line 423
    if-eqz v14, :cond_13

    .line 424
    .line 425
    const/4 v8, 0x2

    .line 426
    goto :goto_e

    .line 427
    :cond_13
    sget-object v14, Lo/e;->c:Ljava/util/UUID;

    .line 428
    .line 429
    invoke-virtual {v13, v14}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v13

    .line 433
    if-eqz v13, :cond_14

    .line 434
    .line 435
    const/4 v8, 0x6

    .line 436
    goto :goto_e

    .line 437
    :cond_14
    add-int/lit8 v9, v9, 0x1

    .line 438
    .line 439
    const/4 v14, 0x2

    .line 440
    goto :goto_d

    .line 441
    :cond_15
    move v8, v12

    .line 442
    :goto_e
    invoke-static {v2, v8}, Lw/f;->n(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    .line 443
    .line 444
    .line 445
    :cond_16
    const/16 v2, 0x3f3

    .line 446
    .line 447
    iget-object v8, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 448
    .line 449
    invoke-virtual {v8, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    if-eqz v2, :cond_17

    .line 454
    .line 455
    iget v2, v4, Lw/h;->z:I

    .line 456
    .line 457
    add-int/2addr v2, v12

    .line 458
    iput v2, v4, Lw/h;->z:I

    .line 459
    .line 460
    :cond_17
    iget-object v2, v4, Lw/h;->n:Lo/E;

    .line 461
    .line 462
    const/4 v8, 0x4

    .line 463
    if-nez v2, :cond_18

    .line 464
    .line 465
    move/from16 v20, v8

    .line 466
    .line 467
    const/4 v11, 0x5

    .line 468
    const/16 v13, 0xd

    .line 469
    .line 470
    const/16 v16, 0x8

    .line 471
    .line 472
    const/16 v17, 0x7

    .line 473
    .line 474
    const/16 v18, 0x6

    .line 475
    .line 476
    const/16 v21, 0x9

    .line 477
    .line 478
    goto/16 :goto_1f

    .line 479
    .line 480
    :cond_18
    iget v9, v2, Lo/E;->j:I

    .line 481
    .line 482
    iget-object v15, v4, Lw/h;->a:Landroid/content/Context;

    .line 483
    .line 484
    iget v5, v4, Lw/h;->v:I

    .line 485
    .line 486
    if-ne v5, v8, :cond_19

    .line 487
    .line 488
    move v5, v12

    .line 489
    goto :goto_f

    .line 490
    :cond_19
    move v5, v11

    .line 491
    :goto_f
    const/16 v8, 0x3e9

    .line 492
    .line 493
    if-ne v9, v8, :cond_1a

    .line 494
    .line 495
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 496
    .line 497
    const/16 v8, 0x14

    .line 498
    .line 499
    invoke-direct {v5, v8, v11}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 500
    .line 501
    .line 502
    const/4 v11, 0x5

    .line 503
    :goto_10
    const/16 v13, 0xd

    .line 504
    .line 505
    const/16 v16, 0x8

    .line 506
    .line 507
    const/16 v17, 0x7

    .line 508
    .line 509
    const/16 v18, 0x6

    .line 510
    .line 511
    const/16 v20, 0x4

    .line 512
    .line 513
    :goto_11
    const/16 v21, 0x9

    .line 514
    .line 515
    goto/16 :goto_1e

    .line 516
    .line 517
    :cond_1a
    instance-of v8, v2, Lv/m;

    .line 518
    .line 519
    if-eqz v8, :cond_1c

    .line 520
    .line 521
    move-object v8, v2

    .line 522
    check-cast v8, Lv/m;

    .line 523
    .line 524
    iget v14, v8, Lv/m;->l:I

    .line 525
    .line 526
    if-ne v14, v12, :cond_1b

    .line 527
    .line 528
    move v14, v12

    .line 529
    goto :goto_12

    .line 530
    :cond_1b
    move v14, v11

    .line 531
    :goto_12
    iget v8, v8, Lv/m;->p:I

    .line 532
    .line 533
    goto :goto_13

    .line 534
    :cond_1c
    move v8, v11

    .line 535
    move v14, v8

    .line 536
    :goto_13
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 537
    .line 538
    .line 539
    move-result-object v12

    .line 540
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 541
    .line 542
    .line 543
    instance-of v11, v12, Ljava/io/IOException;

    .line 544
    .line 545
    const/16 v22, 0x19

    .line 546
    .line 547
    const/16 v23, 0x1a

    .line 548
    .line 549
    const/16 v13, 0x17

    .line 550
    .line 551
    if-eqz v11, :cond_31

    .line 552
    .line 553
    instance-of v8, v12, Lt/u;

    .line 554
    .line 555
    if-eqz v8, :cond_1d

    .line 556
    .line 557
    check-cast v12, Lt/u;

    .line 558
    .line 559
    iget v5, v12, Lt/u;->m:I

    .line 560
    .line 561
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 562
    .line 563
    const/4 v11, 0x5

    .line 564
    invoke-direct {v8, v11, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 565
    .line 566
    .line 567
    move-object v5, v8

    .line 568
    goto :goto_10

    .line 569
    :cond_1d
    const/4 v11, 0x5

    .line 570
    instance-of v8, v12, Lt/t;

    .line 571
    .line 572
    if-nez v8, :cond_1e

    .line 573
    .line 574
    instance-of v8, v12, Lo/D;

    .line 575
    .line 576
    if-eqz v8, :cond_1f

    .line 577
    .line 578
    :cond_1e
    const/4 v9, 0x0

    .line 579
    const/4 v12, 0x4

    .line 580
    const/4 v13, 0x7

    .line 581
    const/4 v14, 0x6

    .line 582
    const/16 v15, 0x8

    .line 583
    .line 584
    goto/16 :goto_19

    .line 585
    .line 586
    :cond_1f
    instance-of v5, v12, Lt/s;

    .line 587
    .line 588
    if-nez v5, :cond_20

    .line 589
    .line 590
    instance-of v8, v12, Lt/A;

    .line 591
    .line 592
    if-eqz v8, :cond_21

    .line 593
    .line 594
    :cond_20
    const/16 v8, 0x9

    .line 595
    .line 596
    const/4 v9, 0x0

    .line 597
    goto/16 :goto_17

    .line 598
    .line 599
    :cond_21
    const/16 v5, 0x3ea

    .line 600
    .line 601
    if-ne v9, v5, :cond_22

    .line 602
    .line 603
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 604
    .line 605
    const/16 v8, 0x15

    .line 606
    .line 607
    const/4 v9, 0x0

    .line 608
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 609
    .line 610
    .line 611
    goto :goto_10

    .line 612
    :cond_22
    instance-of v5, v12, LA/d;

    .line 613
    .line 614
    if-eqz v5, :cond_29

    .line 615
    .line 616
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 617
    .line 618
    .line 619
    move-result-object v5

    .line 620
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 621
    .line 622
    .line 623
    instance-of v8, v5, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 624
    .line 625
    if-eqz v8, :cond_23

    .line 626
    .line 627
    check-cast v5, Landroid/media/MediaDrm$MediaDrmStateException;

    .line 628
    .line 629
    invoke-virtual {v5}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    .line 630
    .line 631
    .line 632
    move-result-object v5

    .line 633
    invoke-static {v5}, Lr/w;->v(Ljava/lang/String;)I

    .line 634
    .line 635
    .line 636
    move-result v5

    .line 637
    invoke-static {v5}, Lr/w;->u(I)I

    .line 638
    .line 639
    .line 640
    move-result v8

    .line 641
    packed-switch v8, :pswitch_data_0

    .line 642
    .line 643
    .line 644
    const/16 v8, 0x1b

    .line 645
    .line 646
    goto :goto_14

    .line 647
    :pswitch_0
    move/from16 v8, v23

    .line 648
    .line 649
    goto :goto_14

    .line 650
    :pswitch_1
    move/from16 v8, v22

    .line 651
    .line 652
    goto :goto_14

    .line 653
    :pswitch_2
    const/16 v8, 0x1c

    .line 654
    .line 655
    goto :goto_14

    .line 656
    :pswitch_3
    const/16 v8, 0x18

    .line 657
    .line 658
    :goto_14
    new-instance v9, Lio/flutter/plugin/editing/l;

    .line 659
    .line 660
    invoke-direct {v9, v8, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 661
    .line 662
    .line 663
    move-object v5, v9

    .line 664
    goto/16 :goto_10

    .line 665
    .line 666
    :cond_23
    sget v8, Lr/w;->a:I

    .line 667
    .line 668
    if-lt v8, v13, :cond_24

    .line 669
    .line 670
    instance-of v8, v5, Landroid/media/MediaDrmResetException;

    .line 671
    .line 672
    if-eqz v8, :cond_24

    .line 673
    .line 674
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 675
    .line 676
    const/4 v8, 0x0

    .line 677
    const/16 v9, 0x1b

    .line 678
    .line 679
    invoke-direct {v5, v9, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 680
    .line 681
    .line 682
    goto/16 :goto_10

    .line 683
    .line 684
    :cond_24
    const/4 v8, 0x0

    .line 685
    instance-of v9, v5, Landroid/media/NotProvisionedException;

    .line 686
    .line 687
    if-eqz v9, :cond_25

    .line 688
    .line 689
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 690
    .line 691
    const/16 v15, 0x18

    .line 692
    .line 693
    invoke-direct {v5, v15, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 694
    .line 695
    .line 696
    goto/16 :goto_10

    .line 697
    .line 698
    :cond_25
    instance-of v9, v5, Landroid/media/DeniedByServerException;

    .line 699
    .line 700
    if-eqz v9, :cond_26

    .line 701
    .line 702
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 703
    .line 704
    const/16 v9, 0x1d

    .line 705
    .line 706
    invoke-direct {v5, v9, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 707
    .line 708
    .line 709
    goto/16 :goto_10

    .line 710
    .line 711
    :cond_26
    instance-of v9, v5, LA/l;

    .line 712
    .line 713
    if-eqz v9, :cond_27

    .line 714
    .line 715
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 716
    .line 717
    invoke-direct {v5, v13, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 718
    .line 719
    .line 720
    goto/16 :goto_10

    .line 721
    .line 722
    :cond_27
    instance-of v5, v5, LA/a;

    .line 723
    .line 724
    if-eqz v5, :cond_28

    .line 725
    .line 726
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 727
    .line 728
    const/16 v9, 0x1c

    .line 729
    .line 730
    invoke-direct {v5, v9, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 731
    .line 732
    .line 733
    goto/16 :goto_10

    .line 734
    .line 735
    :cond_28
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 736
    .line 737
    const/16 v9, 0x1e

    .line 738
    .line 739
    invoke-direct {v5, v9, v8}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 740
    .line 741
    .line 742
    goto/16 :goto_10

    .line 743
    .line 744
    :cond_29
    instance-of v5, v12, Lt/p;

    .line 745
    .line 746
    if-eqz v5, :cond_2b

    .line 747
    .line 748
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 749
    .line 750
    .line 751
    move-result-object v5

    .line 752
    instance-of v5, v5, Ljava/io/FileNotFoundException;

    .line 753
    .line 754
    if-eqz v5, :cond_2b

    .line 755
    .line 756
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 757
    .line 758
    .line 759
    move-result-object v5

    .line 760
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 761
    .line 762
    .line 763
    invoke-virtual {v5}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 764
    .line 765
    .line 766
    move-result-object v5

    .line 767
    instance-of v8, v5, Landroid/system/ErrnoException;

    .line 768
    .line 769
    if-eqz v8, :cond_2a

    .line 770
    .line 771
    check-cast v5, Landroid/system/ErrnoException;

    .line 772
    .line 773
    iget v5, v5, Landroid/system/ErrnoException;->errno:I

    .line 774
    .line 775
    sget v8, Landroid/system/OsConstants;->EACCES:I

    .line 776
    .line 777
    if-ne v5, v8, :cond_2a

    .line 778
    .line 779
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 780
    .line 781
    const/16 v8, 0x20

    .line 782
    .line 783
    const/4 v9, 0x0

    .line 784
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 785
    .line 786
    .line 787
    goto/16 :goto_10

    .line 788
    .line 789
    :cond_2a
    const/4 v9, 0x0

    .line 790
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 791
    .line 792
    const/16 v8, 0x1f

    .line 793
    .line 794
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 795
    .line 796
    .line 797
    goto/16 :goto_10

    .line 798
    .line 799
    :cond_2b
    const/4 v9, 0x0

    .line 800
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 801
    .line 802
    const/16 v8, 0x9

    .line 803
    .line 804
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 805
    .line 806
    .line 807
    :goto_15
    move/from16 v21, v8

    .line 808
    .line 809
    const/16 v13, 0xd

    .line 810
    .line 811
    const/16 v16, 0x8

    .line 812
    .line 813
    const/16 v17, 0x7

    .line 814
    .line 815
    const/16 v18, 0x6

    .line 816
    .line 817
    :goto_16
    const/16 v20, 0x4

    .line 818
    .line 819
    goto/16 :goto_1e

    .line 820
    .line 821
    :goto_17
    invoke-static {v15}, Lr/n;->c(Landroid/content/Context;)Lr/n;

    .line 822
    .line 823
    .line 824
    move-result-object v13

    .line 825
    invoke-virtual {v13}, Lr/n;->d()I

    .line 826
    .line 827
    .line 828
    move-result v13

    .line 829
    const/4 v14, 0x1

    .line 830
    if-ne v13, v14, :cond_2c

    .line 831
    .line 832
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 833
    .line 834
    const/4 v12, 0x3

    .line 835
    invoke-direct {v5, v12, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 836
    .line 837
    .line 838
    goto :goto_15

    .line 839
    :cond_2c
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 840
    .line 841
    .line 842
    move-result-object v13

    .line 843
    instance-of v14, v13, Ljava/net/UnknownHostException;

    .line 844
    .line 845
    if-eqz v14, :cond_2d

    .line 846
    .line 847
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 848
    .line 849
    const/4 v14, 0x6

    .line 850
    invoke-direct {v5, v14, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 851
    .line 852
    .line 853
    move/from16 v21, v8

    .line 854
    .line 855
    move/from16 v18, v14

    .line 856
    .line 857
    const/16 v13, 0xd

    .line 858
    .line 859
    const/16 v16, 0x8

    .line 860
    .line 861
    const/16 v17, 0x7

    .line 862
    .line 863
    goto :goto_16

    .line 864
    :cond_2d
    const/4 v14, 0x6

    .line 865
    instance-of v13, v13, Ljava/net/SocketTimeoutException;

    .line 866
    .line 867
    if-eqz v13, :cond_2e

    .line 868
    .line 869
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 870
    .line 871
    const/4 v13, 0x7

    .line 872
    invoke-direct {v5, v13, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 873
    .line 874
    .line 875
    move/from16 v21, v8

    .line 876
    .line 877
    move/from16 v17, v13

    .line 878
    .line 879
    move/from16 v18, v14

    .line 880
    .line 881
    const/16 v13, 0xd

    .line 882
    .line 883
    const/16 v16, 0x8

    .line 884
    .line 885
    goto :goto_16

    .line 886
    :cond_2e
    const/4 v13, 0x7

    .line 887
    if-eqz v5, :cond_2f

    .line 888
    .line 889
    check-cast v12, Lt/s;

    .line 890
    .line 891
    iget v5, v12, Lt/s;->l:I

    .line 892
    .line 893
    const/4 v12, 0x1

    .line 894
    if-ne v5, v12, :cond_2f

    .line 895
    .line 896
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 897
    .line 898
    const/4 v12, 0x4

    .line 899
    invoke-direct {v5, v12, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 900
    .line 901
    .line 902
    move/from16 v21, v8

    .line 903
    .line 904
    move/from16 v20, v12

    .line 905
    .line 906
    move/from16 v17, v13

    .line 907
    .line 908
    move/from16 v18, v14

    .line 909
    .line 910
    const/16 v13, 0xd

    .line 911
    .line 912
    const/16 v16, 0x8

    .line 913
    .line 914
    goto/16 :goto_1e

    .line 915
    .line 916
    :cond_2f
    const/4 v12, 0x4

    .line 917
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 918
    .line 919
    const/16 v15, 0x8

    .line 920
    .line 921
    invoke-direct {v5, v15, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 922
    .line 923
    .line 924
    move/from16 v21, v8

    .line 925
    .line 926
    move/from16 v20, v12

    .line 927
    .line 928
    move/from16 v17, v13

    .line 929
    .line 930
    move/from16 v18, v14

    .line 931
    .line 932
    move/from16 v16, v15

    .line 933
    .line 934
    :goto_18
    const/16 v13, 0xd

    .line 935
    .line 936
    goto/16 :goto_1e

    .line 937
    .line 938
    :goto_19
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 939
    .line 940
    if-eqz v5, :cond_30

    .line 941
    .line 942
    const/16 v5, 0xa

    .line 943
    .line 944
    goto :goto_1a

    .line 945
    :cond_30
    const/16 v5, 0xb

    .line 946
    .line 947
    :goto_1a
    invoke-direct {v8, v5, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 948
    .line 949
    .line 950
    move-object v5, v8

    .line 951
    move/from16 v20, v12

    .line 952
    .line 953
    move/from16 v17, v13

    .line 954
    .line 955
    move/from16 v18, v14

    .line 956
    .line 957
    move/from16 v16, v15

    .line 958
    .line 959
    const/16 v13, 0xd

    .line 960
    .line 961
    goto/16 :goto_11

    .line 962
    .line 963
    :cond_31
    const/4 v5, 0x0

    .line 964
    const/16 v9, 0x1b

    .line 965
    .line 966
    const/4 v11, 0x5

    .line 967
    const/16 v15, 0x18

    .line 968
    .line 969
    const/16 v16, 0x8

    .line 970
    .line 971
    const/16 v17, 0x7

    .line 972
    .line 973
    const/16 v18, 0x6

    .line 974
    .line 975
    const/16 v20, 0x4

    .line 976
    .line 977
    const/16 v21, 0x9

    .line 978
    .line 979
    const/16 v24, 0x1c

    .line 980
    .line 981
    if-eqz v14, :cond_33

    .line 982
    .line 983
    if-eqz v8, :cond_32

    .line 984
    .line 985
    const/4 v9, 0x1

    .line 986
    if-ne v8, v9, :cond_33

    .line 987
    .line 988
    :cond_32
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 989
    .line 990
    const/16 v9, 0x23

    .line 991
    .line 992
    invoke-direct {v8, v9, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 993
    .line 994
    .line 995
    :goto_1b
    move-object v5, v8

    .line 996
    goto :goto_18

    .line 997
    :cond_33
    if-eqz v14, :cond_34

    .line 998
    .line 999
    const/4 v9, 0x3

    .line 1000
    if-ne v8, v9, :cond_34

    .line 1001
    .line 1002
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1003
    .line 1004
    const/16 v9, 0xf

    .line 1005
    .line 1006
    invoke-direct {v8, v9, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1007
    .line 1008
    .line 1009
    goto :goto_1b

    .line 1010
    :cond_34
    if-eqz v14, :cond_35

    .line 1011
    .line 1012
    const/4 v9, 0x2

    .line 1013
    if-ne v8, v9, :cond_35

    .line 1014
    .line 1015
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1016
    .line 1017
    invoke-direct {v8, v13, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1018
    .line 1019
    .line 1020
    goto :goto_1b

    .line 1021
    :cond_35
    instance-of v5, v12, LE/t;

    .line 1022
    .line 1023
    if-eqz v5, :cond_36

    .line 1024
    .line 1025
    check-cast v12, LE/t;

    .line 1026
    .line 1027
    iget-object v5, v12, LE/t;->m:Ljava/lang/String;

    .line 1028
    .line 1029
    invoke-static {v5}, Lr/w;->v(Ljava/lang/String;)I

    .line 1030
    .line 1031
    .line 1032
    move-result v5

    .line 1033
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1034
    .line 1035
    const/16 v13, 0xd

    .line 1036
    .line 1037
    invoke-direct {v8, v13, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1038
    .line 1039
    .line 1040
    :goto_1c
    move-object v5, v8

    .line 1041
    goto/16 :goto_1e

    .line 1042
    .line 1043
    :cond_36
    const/16 v13, 0xd

    .line 1044
    .line 1045
    instance-of v5, v12, LE/p;

    .line 1046
    .line 1047
    const/16 v8, 0xe

    .line 1048
    .line 1049
    if-eqz v5, :cond_37

    .line 1050
    .line 1051
    check-cast v12, LE/p;

    .line 1052
    .line 1053
    iget v5, v12, LE/p;->j:I

    .line 1054
    .line 1055
    new-instance v9, Lio/flutter/plugin/editing/l;

    .line 1056
    .line 1057
    invoke-direct {v9, v8, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1058
    .line 1059
    .line 1060
    move-object v5, v9

    .line 1061
    goto :goto_1e

    .line 1062
    :cond_37
    instance-of v5, v12, Ljava/lang/OutOfMemoryError;

    .line 1063
    .line 1064
    if-eqz v5, :cond_38

    .line 1065
    .line 1066
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 1067
    .line 1068
    const/4 v9, 0x0

    .line 1069
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1070
    .line 1071
    .line 1072
    goto :goto_1e

    .line 1073
    :cond_38
    instance-of v5, v12, Lx/j;

    .line 1074
    .line 1075
    if-eqz v5, :cond_39

    .line 1076
    .line 1077
    check-cast v12, Lx/j;

    .line 1078
    .line 1079
    iget v5, v12, Lx/j;->j:I

    .line 1080
    .line 1081
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1082
    .line 1083
    const/16 v9, 0x11

    .line 1084
    .line 1085
    invoke-direct {v8, v9, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1086
    .line 1087
    .line 1088
    goto :goto_1c

    .line 1089
    :cond_39
    instance-of v5, v12, Lx/k;

    .line 1090
    .line 1091
    if-eqz v5, :cond_3a

    .line 1092
    .line 1093
    check-cast v12, Lx/k;

    .line 1094
    .line 1095
    iget v5, v12, Lx/k;->j:I

    .line 1096
    .line 1097
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1098
    .line 1099
    const/16 v9, 0x12

    .line 1100
    .line 1101
    invoke-direct {v8, v9, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1102
    .line 1103
    .line 1104
    goto :goto_1c

    .line 1105
    :cond_3a
    instance-of v5, v12, Landroid/media/MediaCodec$CryptoException;

    .line 1106
    .line 1107
    if-eqz v5, :cond_3b

    .line 1108
    .line 1109
    check-cast v12, Landroid/media/MediaCodec$CryptoException;

    .line 1110
    .line 1111
    invoke-virtual {v12}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    .line 1112
    .line 1113
    .line 1114
    move-result v5

    .line 1115
    invoke-static {v5}, Lr/w;->u(I)I

    .line 1116
    .line 1117
    .line 1118
    move-result v8

    .line 1119
    packed-switch v8, :pswitch_data_1

    .line 1120
    .line 1121
    .line 1122
    const/16 v15, 0x1b

    .line 1123
    .line 1124
    goto :goto_1d

    .line 1125
    :pswitch_4
    move/from16 v15, v23

    .line 1126
    .line 1127
    goto :goto_1d

    .line 1128
    :pswitch_5
    move/from16 v15, v22

    .line 1129
    .line 1130
    goto :goto_1d

    .line 1131
    :pswitch_6
    move/from16 v15, v24

    .line 1132
    .line 1133
    :goto_1d
    :pswitch_7
    new-instance v8, Lio/flutter/plugin/editing/l;

    .line 1134
    .line 1135
    invoke-direct {v8, v15, v5}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1136
    .line 1137
    .line 1138
    goto :goto_1c

    .line 1139
    :cond_3b
    new-instance v5, Lio/flutter/plugin/editing/l;

    .line 1140
    .line 1141
    const/16 v8, 0x16

    .line 1142
    .line 1143
    const/4 v9, 0x0

    .line 1144
    invoke-direct {v5, v8, v9}, Lio/flutter/plugin/editing/l;-><init>(II)V

    .line 1145
    .line 1146
    .line 1147
    :goto_1e
    iget-object v8, v4, Lw/h;->c:Landroid/media/metrics/PlaybackSession;

    .line 1148
    .line 1149
    invoke-static {}, Lw/f;->e()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v9

    .line 1153
    iget-wide v14, v4, Lw/h;->d:J

    .line 1154
    .line 1155
    sub-long v14, v6, v14

    .line 1156
    .line 1157
    invoke-static {v9, v14, v15}, Lw/f;->g(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v9

    .line 1161
    iget v12, v5, Lio/flutter/plugin/editing/l;->a:I

    .line 1162
    .line 1163
    invoke-static {v9, v12}, Lw/f;->f(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v9

    .line 1167
    iget v5, v5, Lio/flutter/plugin/editing/l;->b:I

    .line 1168
    .line 1169
    invoke-static {v9, v5}, Lw/f;->u(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v5

    .line 1173
    invoke-static {v5, v2}, Lw/f;->h(Landroid/media/metrics/PlaybackErrorEvent$Builder;Lo/E;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    .line 1174
    .line 1175
    .line 1176
    move-result-object v2

    .line 1177
    invoke-static {v2}, Lw/f;->i(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    .line 1178
    .line 1179
    .line 1180
    move-result-object v2

    .line 1181
    invoke-static {v8, v2}, Lw/f;->q(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 1182
    .line 1183
    .line 1184
    const/4 v14, 0x1

    .line 1185
    iput-boolean v14, v4, Lw/h;->A:Z

    .line 1186
    .line 1187
    const/4 v8, 0x0

    .line 1188
    iput-object v8, v4, Lw/h;->n:Lo/E;

    .line 1189
    .line 1190
    :goto_1f
    iget-object v2, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 1191
    .line 1192
    const/4 v9, 0x2

    .line 1193
    invoke-virtual {v2, v9}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1194
    .line 1195
    .line 1196
    move-result v2

    .line 1197
    if-eqz v2, :cond_47

    .line 1198
    .line 1199
    move-object v2, v3

    .line 1200
    check-cast v2, Lv/D;

    .line 1201
    .line 1202
    invoke-virtual {v2}, Lv/D;->D()V

    .line 1203
    .line 1204
    .line 1205
    iget-object v2, v2, Lv/D;->b0:Lv/b0;

    .line 1206
    .line 1207
    iget-object v2, v2, Lv/b0;->i:LO/x;

    .line 1208
    .line 1209
    iget-object v2, v2, LO/x;->d:Lo/V;

    .line 1210
    .line 1211
    invoke-virtual {v2, v9}, Lo/V;->a(I)Z

    .line 1212
    .line 1213
    .line 1214
    move-result v5

    .line 1215
    const/4 v14, 0x1

    .line 1216
    invoke-virtual {v2, v14}, Lo/V;->a(I)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v12

    .line 1220
    const/4 v9, 0x3

    .line 1221
    invoke-virtual {v2, v9}, Lo/V;->a(I)Z

    .line 1222
    .line 1223
    .line 1224
    move-result v2

    .line 1225
    if-nez v5, :cond_3d

    .line 1226
    .line 1227
    if-nez v12, :cond_3d

    .line 1228
    .line 1229
    if-eqz v2, :cond_3c

    .line 1230
    .line 1231
    goto :goto_20

    .line 1232
    :cond_3c
    move v14, v9

    .line 1233
    move/from16 v15, v20

    .line 1234
    .line 1235
    const/4 v2, 0x0

    .line 1236
    goto/16 :goto_27

    .line 1237
    .line 1238
    :cond_3d
    :goto_20
    if-nez v5, :cond_40

    .line 1239
    .line 1240
    iget-object v5, v4, Lw/h;->r:Lo/n;

    .line 1241
    .line 1242
    sget v8, Lr/w;->a:I

    .line 1243
    .line 1244
    const/4 v8, 0x0

    .line 1245
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1246
    .line 1247
    .line 1248
    move-result v5

    .line 1249
    if-eqz v5, :cond_3e

    .line 1250
    .line 1251
    move v14, v9

    .line 1252
    move/from16 v15, v20

    .line 1253
    .line 1254
    goto :goto_22

    .line 1255
    :cond_3e
    iget-object v5, v4, Lw/h;->r:Lo/n;

    .line 1256
    .line 1257
    if-nez v5, :cond_3f

    .line 1258
    .line 1259
    move/from16 v19, v9

    .line 1260
    .line 1261
    const/4 v9, 0x1

    .line 1262
    goto :goto_21

    .line 1263
    :cond_3f
    move/from16 v19, v9

    .line 1264
    .line 1265
    const/4 v9, 0x0

    .line 1266
    :goto_21
    iput-object v8, v4, Lw/h;->r:Lo/n;

    .line 1267
    .line 1268
    const/4 v5, 0x1

    .line 1269
    move/from16 v14, v19

    .line 1270
    .line 1271
    move/from16 v15, v20

    .line 1272
    .line 1273
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1274
    .line 1275
    .line 1276
    goto :goto_22

    .line 1277
    :cond_40
    move v14, v9

    .line 1278
    move/from16 v15, v20

    .line 1279
    .line 1280
    const/4 v8, 0x0

    .line 1281
    :goto_22
    if-nez v12, :cond_43

    .line 1282
    .line 1283
    iget-object v5, v4, Lw/h;->s:Lo/n;

    .line 1284
    .line 1285
    sget v9, Lr/w;->a:I

    .line 1286
    .line 1287
    invoke-static {v5, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1288
    .line 1289
    .line 1290
    move-result v5

    .line 1291
    if-eqz v5, :cond_41

    .line 1292
    .line 1293
    goto :goto_24

    .line 1294
    :cond_41
    iget-object v5, v4, Lw/h;->s:Lo/n;

    .line 1295
    .line 1296
    if-nez v5, :cond_42

    .line 1297
    .line 1298
    const/4 v9, 0x1

    .line 1299
    goto :goto_23

    .line 1300
    :cond_42
    const/4 v9, 0x0

    .line 1301
    :goto_23
    iput-object v8, v4, Lw/h;->s:Lo/n;

    .line 1302
    .line 1303
    const/4 v5, 0x0

    .line 1304
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1305
    .line 1306
    .line 1307
    :cond_43
    :goto_24
    if-nez v2, :cond_46

    .line 1308
    .line 1309
    iget-object v2, v4, Lw/h;->t:Lo/n;

    .line 1310
    .line 1311
    sget v5, Lr/w;->a:I

    .line 1312
    .line 1313
    invoke-static {v2, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1314
    .line 1315
    .line 1316
    move-result v2

    .line 1317
    if-eqz v2, :cond_44

    .line 1318
    .line 1319
    goto :goto_26

    .line 1320
    :cond_44
    iget-object v2, v4, Lw/h;->t:Lo/n;

    .line 1321
    .line 1322
    if-nez v2, :cond_45

    .line 1323
    .line 1324
    const/4 v9, 0x1

    .line 1325
    goto :goto_25

    .line 1326
    :cond_45
    const/4 v9, 0x0

    .line 1327
    :goto_25
    iput-object v8, v4, Lw/h;->t:Lo/n;

    .line 1328
    .line 1329
    const/4 v5, 0x2

    .line 1330
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1331
    .line 1332
    .line 1333
    :cond_46
    :goto_26
    move-object v2, v8

    .line 1334
    goto :goto_27

    .line 1335
    :cond_47
    move/from16 v15, v20

    .line 1336
    .line 1337
    const/4 v2, 0x0

    .line 1338
    const/4 v14, 0x3

    .line 1339
    :goto_27
    iget-object v5, v4, Lw/h;->o:LH/p;

    .line 1340
    .line 1341
    invoke-virtual {v4, v5}, Lw/h;->a(LH/p;)Z

    .line 1342
    .line 1343
    .line 1344
    move-result v5

    .line 1345
    if-eqz v5, :cond_4a

    .line 1346
    .line 1347
    iget-object v5, v4, Lw/h;->o:LH/p;

    .line 1348
    .line 1349
    iget-object v8, v5, LH/p;->k:Ljava/lang/Object;

    .line 1350
    .line 1351
    check-cast v8, Lo/n;

    .line 1352
    .line 1353
    iget v9, v8, Lo/n;->v:I

    .line 1354
    .line 1355
    const/4 v12, -0x1

    .line 1356
    if-eq v9, v12, :cond_4a

    .line 1357
    .line 1358
    iget v5, v5, LH/p;->j:I

    .line 1359
    .line 1360
    iget-object v9, v4, Lw/h;->r:Lo/n;

    .line 1361
    .line 1362
    sget v12, Lr/w;->a:I

    .line 1363
    .line 1364
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1365
    .line 1366
    .line 1367
    move-result v9

    .line 1368
    if-eqz v9, :cond_48

    .line 1369
    .line 1370
    goto :goto_29

    .line 1371
    :cond_48
    iget-object v9, v4, Lw/h;->r:Lo/n;

    .line 1372
    .line 1373
    if-nez v9, :cond_49

    .line 1374
    .line 1375
    if-nez v5, :cond_49

    .line 1376
    .line 1377
    const/4 v9, 0x1

    .line 1378
    goto :goto_28

    .line 1379
    :cond_49
    move v9, v5

    .line 1380
    :goto_28
    iput-object v8, v4, Lw/h;->r:Lo/n;

    .line 1381
    .line 1382
    const/4 v5, 0x1

    .line 1383
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1384
    .line 1385
    .line 1386
    :goto_29
    iput-object v2, v4, Lw/h;->o:LH/p;

    .line 1387
    .line 1388
    :cond_4a
    iget-object v5, v4, Lw/h;->p:LH/p;

    .line 1389
    .line 1390
    invoke-virtual {v4, v5}, Lw/h;->a(LH/p;)Z

    .line 1391
    .line 1392
    .line 1393
    move-result v5

    .line 1394
    if-eqz v5, :cond_4d

    .line 1395
    .line 1396
    iget-object v5, v4, Lw/h;->p:LH/p;

    .line 1397
    .line 1398
    iget-object v8, v5, LH/p;->k:Ljava/lang/Object;

    .line 1399
    .line 1400
    check-cast v8, Lo/n;

    .line 1401
    .line 1402
    iget v5, v5, LH/p;->j:I

    .line 1403
    .line 1404
    iget-object v9, v4, Lw/h;->s:Lo/n;

    .line 1405
    .line 1406
    sget v12, Lr/w;->a:I

    .line 1407
    .line 1408
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1409
    .line 1410
    .line 1411
    move-result v9

    .line 1412
    if-eqz v9, :cond_4b

    .line 1413
    .line 1414
    goto :goto_2b

    .line 1415
    :cond_4b
    iget-object v9, v4, Lw/h;->s:Lo/n;

    .line 1416
    .line 1417
    if-nez v9, :cond_4c

    .line 1418
    .line 1419
    if-nez v5, :cond_4c

    .line 1420
    .line 1421
    const/4 v9, 0x1

    .line 1422
    goto :goto_2a

    .line 1423
    :cond_4c
    move v9, v5

    .line 1424
    :goto_2a
    iput-object v8, v4, Lw/h;->s:Lo/n;

    .line 1425
    .line 1426
    const/4 v5, 0x0

    .line 1427
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1428
    .line 1429
    .line 1430
    :goto_2b
    iput-object v2, v4, Lw/h;->p:LH/p;

    .line 1431
    .line 1432
    :cond_4d
    iget-object v5, v4, Lw/h;->q:LH/p;

    .line 1433
    .line 1434
    invoke-virtual {v4, v5}, Lw/h;->a(LH/p;)Z

    .line 1435
    .line 1436
    .line 1437
    move-result v5

    .line 1438
    if-eqz v5, :cond_50

    .line 1439
    .line 1440
    iget-object v5, v4, Lw/h;->q:LH/p;

    .line 1441
    .line 1442
    iget-object v8, v5, LH/p;->k:Ljava/lang/Object;

    .line 1443
    .line 1444
    check-cast v8, Lo/n;

    .line 1445
    .line 1446
    iget v5, v5, LH/p;->j:I

    .line 1447
    .line 1448
    iget-object v9, v4, Lw/h;->t:Lo/n;

    .line 1449
    .line 1450
    sget v12, Lr/w;->a:I

    .line 1451
    .line 1452
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1453
    .line 1454
    .line 1455
    move-result v9

    .line 1456
    if-eqz v9, :cond_4e

    .line 1457
    .line 1458
    goto :goto_2d

    .line 1459
    :cond_4e
    iget-object v9, v4, Lw/h;->t:Lo/n;

    .line 1460
    .line 1461
    if-nez v9, :cond_4f

    .line 1462
    .line 1463
    if-nez v5, :cond_4f

    .line 1464
    .line 1465
    const/4 v9, 0x1

    .line 1466
    goto :goto_2c

    .line 1467
    :cond_4f
    move v9, v5

    .line 1468
    :goto_2c
    iput-object v8, v4, Lw/h;->t:Lo/n;

    .line 1469
    .line 1470
    const/4 v5, 0x2

    .line 1471
    invoke-virtual/range {v4 .. v9}, Lw/h;->e(IJLo/n;I)V

    .line 1472
    .line 1473
    .line 1474
    :goto_2d
    iput-object v2, v4, Lw/h;->q:LH/p;

    .line 1475
    .line 1476
    :cond_50
    iget-object v2, v4, Lw/h;->a:Landroid/content/Context;

    .line 1477
    .line 1478
    invoke-static {v2}, Lr/n;->c(Landroid/content/Context;)Lr/n;

    .line 1479
    .line 1480
    .line 1481
    move-result-object v2

    .line 1482
    invoke-virtual {v2}, Lr/n;->d()I

    .line 1483
    .line 1484
    .line 1485
    move-result v2

    .line 1486
    packed-switch v2, :pswitch_data_2

    .line 1487
    .line 1488
    .line 1489
    :pswitch_8
    const/4 v5, 0x1

    .line 1490
    goto :goto_2e

    .line 1491
    :pswitch_9
    move/from16 v5, v17

    .line 1492
    .line 1493
    goto :goto_2e

    .line 1494
    :pswitch_a
    move/from16 v5, v16

    .line 1495
    .line 1496
    goto :goto_2e

    .line 1497
    :pswitch_b
    move v5, v14

    .line 1498
    goto :goto_2e

    .line 1499
    :pswitch_c
    move/from16 v5, v18

    .line 1500
    .line 1501
    goto :goto_2e

    .line 1502
    :pswitch_d
    move v5, v11

    .line 1503
    goto :goto_2e

    .line 1504
    :pswitch_e
    move v5, v15

    .line 1505
    goto :goto_2e

    .line 1506
    :pswitch_f
    const/4 v5, 0x2

    .line 1507
    goto :goto_2e

    .line 1508
    :pswitch_10
    move/from16 v5, v21

    .line 1509
    .line 1510
    goto :goto_2e

    .line 1511
    :pswitch_11
    const/4 v5, 0x0

    .line 1512
    :goto_2e
    iget v2, v4, Lw/h;->m:I

    .line 1513
    .line 1514
    if-eq v5, v2, :cond_51

    .line 1515
    .line 1516
    iput v5, v4, Lw/h;->m:I

    .line 1517
    .line 1518
    iget-object v2, v4, Lw/h;->c:Landroid/media/metrics/PlaybackSession;

    .line 1519
    .line 1520
    invoke-static {}, Lw/f;->a()Landroid/media/metrics/NetworkEvent$Builder;

    .line 1521
    .line 1522
    .line 1523
    move-result-object v8

    .line 1524
    invoke-static {v8, v5}, Lw/f;->b(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1525
    .line 1526
    .line 1527
    move-result-object v5

    .line 1528
    iget-wide v8, v4, Lw/h;->d:J

    .line 1529
    .line 1530
    sub-long v8, v6, v8

    .line 1531
    .line 1532
    invoke-static {v5, v8, v9}, Lw/f;->c(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v5

    .line 1536
    invoke-static {v5}, Lw/f;->d(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v5

    .line 1540
    invoke-static {v2, v5}, Lw/f;->p(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    .line 1541
    .line 1542
    .line 1543
    :cond_51
    check-cast v3, Lv/D;

    .line 1544
    .line 1545
    invoke-virtual {v3}, Lv/D;->D()V

    .line 1546
    .line 1547
    .line 1548
    iget-object v2, v3, Lv/D;->b0:Lv/b0;

    .line 1549
    .line 1550
    iget v2, v2, Lv/b0;->e:I

    .line 1551
    .line 1552
    const/4 v9, 0x2

    .line 1553
    if-eq v2, v9, :cond_52

    .line 1554
    .line 1555
    const/4 v9, 0x0

    .line 1556
    iput-boolean v9, v4, Lw/h;->u:Z

    .line 1557
    .line 1558
    goto :goto_2f

    .line 1559
    :cond_52
    const/4 v9, 0x0

    .line 1560
    :goto_2f
    invoke-virtual {v3}, Lv/D;->D()V

    .line 1561
    .line 1562
    .line 1563
    iget-object v2, v3, Lv/D;->b0:Lv/b0;

    .line 1564
    .line 1565
    iget-object v2, v2, Lv/b0;->f:Lv/m;

    .line 1566
    .line 1567
    if-nez v2, :cond_53

    .line 1568
    .line 1569
    iput-boolean v9, v4, Lw/h;->w:Z

    .line 1570
    .line 1571
    const/16 v5, 0xa

    .line 1572
    .line 1573
    goto :goto_30

    .line 1574
    :cond_53
    iget-object v2, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 1575
    .line 1576
    const/16 v5, 0xa

    .line 1577
    .line 1578
    invoke-virtual {v2, v5}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1579
    .line 1580
    .line 1581
    move-result v2

    .line 1582
    if-eqz v2, :cond_54

    .line 1583
    .line 1584
    const/4 v9, 0x1

    .line 1585
    iput-boolean v9, v4, Lw/h;->w:Z

    .line 1586
    .line 1587
    :cond_54
    :goto_30
    invoke-virtual {v3}, Lv/D;->D()V

    .line 1588
    .line 1589
    .line 1590
    iget-object v2, v3, Lv/D;->b0:Lv/b0;

    .line 1591
    .line 1592
    iget v2, v2, Lv/b0;->e:I

    .line 1593
    .line 1594
    iget-boolean v8, v4, Lw/h;->u:Z

    .line 1595
    .line 1596
    if-eqz v8, :cond_55

    .line 1597
    .line 1598
    move v13, v11

    .line 1599
    :goto_31
    const/4 v14, 0x1

    .line 1600
    goto/16 :goto_33

    .line 1601
    .line 1602
    :cond_55
    iget-boolean v8, v4, Lw/h;->w:Z

    .line 1603
    .line 1604
    if-eqz v8, :cond_56

    .line 1605
    .line 1606
    goto :goto_31

    .line 1607
    :cond_56
    if-ne v2, v15, :cond_57

    .line 1608
    .line 1609
    const/16 v13, 0xb

    .line 1610
    .line 1611
    goto :goto_31

    .line 1612
    :cond_57
    const/16 v13, 0xc

    .line 1613
    .line 1614
    const/4 v9, 0x2

    .line 1615
    if-ne v2, v9, :cond_5c

    .line 1616
    .line 1617
    iget v2, v4, Lw/h;->l:I

    .line 1618
    .line 1619
    if-eqz v2, :cond_5b

    .line 1620
    .line 1621
    if-eq v2, v9, :cond_5b

    .line 1622
    .line 1623
    if-ne v2, v13, :cond_58

    .line 1624
    .line 1625
    goto :goto_32

    .line 1626
    :cond_58
    invoke-virtual {v3}, Lv/D;->o()Z

    .line 1627
    .line 1628
    .line 1629
    move-result v2

    .line 1630
    if-nez v2, :cond_59

    .line 1631
    .line 1632
    move/from16 v13, v17

    .line 1633
    .line 1634
    goto :goto_31

    .line 1635
    :cond_59
    invoke-virtual {v3}, Lv/D;->D()V

    .line 1636
    .line 1637
    .line 1638
    iget-object v2, v3, Lv/D;->b0:Lv/b0;

    .line 1639
    .line 1640
    iget v2, v2, Lv/b0;->n:I

    .line 1641
    .line 1642
    if-eqz v2, :cond_5a

    .line 1643
    .line 1644
    move v13, v5

    .line 1645
    goto :goto_31

    .line 1646
    :cond_5a
    move/from16 v13, v18

    .line 1647
    .line 1648
    goto :goto_31

    .line 1649
    :cond_5b
    :goto_32
    move v13, v9

    .line 1650
    goto :goto_31

    .line 1651
    :cond_5c
    if-ne v2, v14, :cond_5f

    .line 1652
    .line 1653
    invoke-virtual {v3}, Lv/D;->o()Z

    .line 1654
    .line 1655
    .line 1656
    move-result v2

    .line 1657
    if-nez v2, :cond_5d

    .line 1658
    .line 1659
    move v13, v15

    .line 1660
    goto :goto_31

    .line 1661
    :cond_5d
    invoke-virtual {v3}, Lv/D;->D()V

    .line 1662
    .line 1663
    .line 1664
    iget-object v2, v3, Lv/D;->b0:Lv/b0;

    .line 1665
    .line 1666
    iget v2, v2, Lv/b0;->n:I

    .line 1667
    .line 1668
    if-eqz v2, :cond_5e

    .line 1669
    .line 1670
    move/from16 v13, v21

    .line 1671
    .line 1672
    goto :goto_31

    .line 1673
    :cond_5e
    move v13, v14

    .line 1674
    goto :goto_31

    .line 1675
    :cond_5f
    const/4 v14, 0x1

    .line 1676
    if-ne v2, v14, :cond_60

    .line 1677
    .line 1678
    iget v2, v4, Lw/h;->l:I

    .line 1679
    .line 1680
    if-eqz v2, :cond_60

    .line 1681
    .line 1682
    goto :goto_33

    .line 1683
    :cond_60
    iget v13, v4, Lw/h;->l:I

    .line 1684
    .line 1685
    :goto_33
    iget v2, v4, Lw/h;->l:I

    .line 1686
    .line 1687
    if-eq v2, v13, :cond_61

    .line 1688
    .line 1689
    iput v13, v4, Lw/h;->l:I

    .line 1690
    .line 1691
    iput-boolean v14, v4, Lw/h;->A:Z

    .line 1692
    .line 1693
    iget-object v2, v4, Lw/h;->c:Landroid/media/metrics/PlaybackSession;

    .line 1694
    .line 1695
    invoke-static {}, Lw/f;->m()Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v3

    .line 1699
    iget v5, v4, Lw/h;->l:I

    .line 1700
    .line 1701
    invoke-static {v3, v5}, Lw/g;->h(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v3

    .line 1705
    iget-wide v8, v4, Lw/h;->d:J

    .line 1706
    .line 1707
    sub-long/2addr v6, v8

    .line 1708
    invoke-static {v3, v6, v7}, Lw/g;->i(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    .line 1709
    .line 1710
    .line 1711
    move-result-object v3

    .line 1712
    invoke-static {v3}, Lw/g;->j(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    .line 1713
    .line 1714
    .line 1715
    move-result-object v3

    .line 1716
    invoke-static {v2, v3}, Lw/g;->o(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 1717
    .line 1718
    .line 1719
    :cond_61
    iget-object v0, v0, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 1720
    .line 1721
    const/16 v2, 0x404

    .line 1722
    .line 1723
    invoke-virtual {v0, v2}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 1724
    .line 1725
    .line 1726
    move-result v0

    .line 1727
    if-eqz v0, :cond_65

    .line 1728
    .line 1729
    iget-object v3, v4, Lw/h;->b:Lw/e;

    .line 1730
    .line 1731
    invoke-virtual {v10, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v0

    .line 1735
    check-cast v0, Lw/a;

    .line 1736
    .line 1737
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1738
    .line 1739
    .line 1740
    monitor-enter v3

    .line 1741
    :try_start_4
    iget-object v2, v3, Lw/e;->f:Ljava/lang/String;

    .line 1742
    .line 1743
    if-eqz v2, :cond_62

    .line 1744
    .line 1745
    iget-object v4, v3, Lw/e;->c:Ljava/util/HashMap;

    .line 1746
    .line 1747
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1748
    .line 1749
    .line 1750
    move-result-object v2

    .line 1751
    check-cast v2, Lw/d;

    .line 1752
    .line 1753
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1754
    .line 1755
    .line 1756
    invoke-virtual {v3, v2}, Lw/e;->a(Lw/d;)V

    .line 1757
    .line 1758
    .line 1759
    goto :goto_34

    .line 1760
    :catchall_2
    move-exception v0

    .line 1761
    goto :goto_36

    .line 1762
    :cond_62
    :goto_34
    iget-object v2, v3, Lw/e;->c:Ljava/util/HashMap;

    .line 1763
    .line 1764
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1765
    .line 1766
    .line 1767
    move-result-object v2

    .line 1768
    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1769
    .line 1770
    .line 1771
    move-result-object v2

    .line 1772
    :cond_63
    :goto_35
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1773
    .line 1774
    .line 1775
    move-result v4

    .line 1776
    if-eqz v4, :cond_64

    .line 1777
    .line 1778
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1779
    .line 1780
    .line 1781
    move-result-object v4

    .line 1782
    check-cast v4, Lw/d;

    .line 1783
    .line 1784
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 1785
    .line 1786
    .line 1787
    iget-boolean v5, v4, Lw/d;->e:Z

    .line 1788
    .line 1789
    if-eqz v5, :cond_63

    .line 1790
    .line 1791
    iget-object v5, v3, Lw/e;->d:Lw/h;

    .line 1792
    .line 1793
    if-eqz v5, :cond_63

    .line 1794
    .line 1795
    iget-object v4, v4, Lw/d;->a:Ljava/lang/String;

    .line 1796
    .line 1797
    invoke-virtual {v5, v0, v4}, Lw/h;->d(Lw/a;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 1798
    .line 1799
    .line 1800
    goto :goto_35

    .line 1801
    :cond_64
    monitor-exit v3

    .line 1802
    return-void

    .line 1803
    :goto_36
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 1804
    throw v0

    .line 1805
    :cond_65
    :goto_37
    return-void

    .line 1806
    nop

    .line 1807
    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    :pswitch_data_1
    .packed-switch 0x1772
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_8
        :pswitch_b
        :pswitch_8
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, LL/F;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LA/f;

    .line 4
    .line 5
    iget-object v1, p0, LL/F;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LI/g;

    .line 8
    .line 9
    check-cast p1, LL/I;

    .line 10
    .line 11
    iget v2, v0, LA/f;->a:I

    .line 12
    .line 13
    iget-object v0, v0, LA/f;->b:LL/C;

    .line 14
    .line 15
    invoke-interface {p1, v2, v0, v1}, LL/I;->B(ILL/C;LI/g;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, LL/F;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lw/a;

    .line 4
    .line 5
    iget-object v1, p0, LL/F;->l:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LI/g;

    .line 8
    .line 9
    check-cast p1, Lw/h;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v2, v0, Lw/a;->d:LL/C;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance v3, LH/p;

    .line 20
    .line 21
    iget-object v4, v1, LI/g;->f:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v4, Lo/n;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget v5, v1, LI/g;->c:I

    .line 29
    .line 30
    iget-object v6, p1, Lw/h;->b:Lw/e;

    .line 31
    .line 32
    iget-object v0, v0, Lw/a;->b:Lo/O;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v6, v0, v2}, Lw/e;->c(Lo/O;LL/C;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-direct {v3, v4, v5, v0}, LH/p;-><init>(Lo/n;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v0, v1, LI/g;->b:I

    .line 45
    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    if-eq v0, v1, :cond_2

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    if-eq v0, v1, :cond_3

    .line 53
    .line 54
    const/4 v1, 0x3

    .line 55
    if-eq v0, v1, :cond_1

    .line 56
    .line 57
    :goto_0
    return-void

    .line 58
    :cond_1
    iput-object v3, p1, Lw/h;->q:LH/p;

    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    iput-object v3, p1, Lw/h;->p:LH/p;

    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    iput-object v3, p1, Lw/h;->o:LH/p;

    .line 65
    .line 66
    return-void
.end method

.method public e(ILo/P;[I)LS0/Z;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    iget v1, v0, LL/F;->j:I

    .line 6
    .line 7
    packed-switch v1, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, LL/F;->k:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v5, v1

    .line 13
    check-cast v5, LO/j;

    .line 14
    .line 15
    iget-object v1, v0, LL/F;->l:Ljava/lang/Object;

    .line 16
    .line 17
    move-object v7, v1

    .line 18
    check-cast v7, Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 21
    .line 22
    .line 23
    move-result-object v8

    .line 24
    const/4 v1, 0x0

    .line 25
    move v4, v1

    .line 26
    :goto_0
    iget v1, v3, Lo/P;->a:I

    .line 27
    .line 28
    if-ge v4, v1, :cond_0

    .line 29
    .line 30
    new-instance v1, LO/n;

    .line 31
    .line 32
    aget v6, p3, v4

    .line 33
    .line 34
    move/from16 v2, p1

    .line 35
    .line 36
    invoke-direct/range {v1 .. v7}, LO/n;-><init>(ILo/P;ILO/j;ILjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v8, v1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v4, v4, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v8}, LS0/F;->f()LS0/Z;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    return-object v1

    .line 50
    :pswitch_0
    iget-object v1, v0, LL/F;->k:Ljava/lang/Object;

    .line 51
    .line 52
    move-object v5, v1

    .line 53
    check-cast v5, LO/j;

    .line 54
    .line 55
    iget-object v1, v0, LL/F;->l:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, [I

    .line 58
    .line 59
    aget v7, v1, p1

    .line 60
    .line 61
    iget v1, v5, Lo/T;->e:I

    .line 62
    .line 63
    iget v2, v5, Lo/T;->f:I

    .line 64
    .line 65
    iget-boolean v4, v5, Lo/T;->g:Z

    .line 66
    .line 67
    const v11, 0x7fffffff

    .line 68
    .line 69
    .line 70
    if-eq v1, v11, :cond_8

    .line 71
    .line 72
    if-ne v2, v11, :cond_1

    .line 73
    .line 74
    goto/16 :goto_6

    .line 75
    .line 76
    :cond_1
    move v8, v11

    .line 77
    const/4 v6, 0x0

    .line 78
    :goto_1
    iget v12, v3, Lo/P;->a:I

    .line 79
    .line 80
    if-ge v6, v12, :cond_7

    .line 81
    .line 82
    iget-object v12, v3, Lo/P;->d:[Lo/n;

    .line 83
    .line 84
    aget-object v12, v12, v6

    .line 85
    .line 86
    iget v13, v12, Lo/n;->u:I

    .line 87
    .line 88
    iget v14, v12, Lo/n;->v:I

    .line 89
    .line 90
    if-lez v13, :cond_6

    .line 91
    .line 92
    if-lez v14, :cond_6

    .line 93
    .line 94
    if-eqz v4, :cond_4

    .line 95
    .line 96
    if-le v13, v14, :cond_2

    .line 97
    .line 98
    const/4 v15, 0x1

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    const/4 v15, 0x0

    .line 101
    :goto_2
    if-le v1, v2, :cond_3

    .line 102
    .line 103
    const/4 v9, 0x1

    .line 104
    goto :goto_3

    .line 105
    :cond_3
    const/4 v9, 0x0

    .line 106
    :goto_3
    if-eq v15, v9, :cond_4

    .line 107
    .line 108
    move v9, v1

    .line 109
    move v15, v2

    .line 110
    goto :goto_4

    .line 111
    :cond_4
    move v15, v1

    .line 112
    move v9, v2

    .line 113
    :goto_4
    mul-int v10, v13, v9

    .line 114
    .line 115
    mul-int v11, v14, v15

    .line 116
    .line 117
    if-lt v10, v11, :cond_5

    .line 118
    .line 119
    new-instance v9, Landroid/graphics/Point;

    .line 120
    .line 121
    invoke-static {v11, v13}, Lr/w;->f(II)I

    .line 122
    .line 123
    .line 124
    move-result v10

    .line 125
    invoke-direct {v9, v15, v10}, Landroid/graphics/Point;-><init>(II)V

    .line 126
    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_5
    new-instance v11, Landroid/graphics/Point;

    .line 130
    .line 131
    invoke-static {v10, v14}, Lr/w;->f(II)I

    .line 132
    .line 133
    .line 134
    move-result v10

    .line 135
    invoke-direct {v11, v10, v9}, Landroid/graphics/Point;-><init>(II)V

    .line 136
    .line 137
    .line 138
    move-object v9, v11

    .line 139
    :goto_5
    iget v10, v12, Lo/n;->u:I

    .line 140
    .line 141
    mul-int v11, v10, v14

    .line 142
    .line 143
    iget v12, v9, Landroid/graphics/Point;->x:I

    .line 144
    .line 145
    int-to-float v12, v12

    .line 146
    const v13, 0x3f7ae148    # 0.98f

    .line 147
    .line 148
    .line 149
    mul-float/2addr v12, v13

    .line 150
    float-to-int v12, v12

    .line 151
    if-lt v10, v12, :cond_6

    .line 152
    .line 153
    iget v9, v9, Landroid/graphics/Point;->y:I

    .line 154
    .line 155
    int-to-float v9, v9

    .line 156
    mul-float/2addr v9, v13

    .line 157
    float-to-int v9, v9

    .line 158
    if-lt v14, v9, :cond_6

    .line 159
    .line 160
    if-ge v11, v8, :cond_6

    .line 161
    .line 162
    move v8, v11

    .line 163
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 164
    .line 165
    const v11, 0x7fffffff

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_7
    move v9, v8

    .line 170
    goto :goto_7

    .line 171
    :cond_8
    :goto_6
    const v9, 0x7fffffff

    .line 172
    .line 173
    .line 174
    :goto_7
    invoke-static {}, LS0/I;->i()LS0/F;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    const/4 v4, 0x0

    .line 179
    :goto_8
    iget v1, v3, Lo/P;->a:I

    .line 180
    .line 181
    if-ge v4, v1, :cond_d

    .line 182
    .line 183
    iget-object v1, v3, Lo/P;->d:[Lo/n;

    .line 184
    .line 185
    aget-object v1, v1, v4

    .line 186
    .line 187
    iget v2, v1, Lo/n;->u:I

    .line 188
    .line 189
    const/4 v6, -0x1

    .line 190
    if-eq v2, v6, :cond_a

    .line 191
    .line 192
    iget v1, v1, Lo/n;->v:I

    .line 193
    .line 194
    if-ne v1, v6, :cond_9

    .line 195
    .line 196
    goto :goto_a

    .line 197
    :cond_9
    mul-int/2addr v2, v1

    .line 198
    :goto_9
    const v11, 0x7fffffff

    .line 199
    .line 200
    .line 201
    goto :goto_b

    .line 202
    :cond_a
    :goto_a
    move v2, v6

    .line 203
    goto :goto_9

    .line 204
    :goto_b
    if-eq v9, v11, :cond_c

    .line 205
    .line 206
    if-eq v2, v6, :cond_b

    .line 207
    .line 208
    if-gt v2, v9, :cond_b

    .line 209
    .line 210
    goto :goto_c

    .line 211
    :cond_b
    const/4 v8, 0x0

    .line 212
    goto :goto_d

    .line 213
    :cond_c
    :goto_c
    const/4 v8, 0x1

    .line 214
    :goto_d
    new-instance v1, LO/q;

    .line 215
    .line 216
    aget v6, p3, v4

    .line 217
    .line 218
    move/from16 v2, p1

    .line 219
    .line 220
    invoke-direct/range {v1 .. v8}, LO/q;-><init>(ILo/P;ILO/j;IIZ)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v10, v1}, LS0/C;->a(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    add-int/lit8 v4, v4, 0x1

    .line 227
    .line 228
    move-object/from16 v3, p2

    .line 229
    .line 230
    goto :goto_8

    .line 231
    :cond_d
    invoke-virtual {v10}, LS0/F;->f()LS0/Z;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    return-object v1

    .line 236
    nop

    .line 237
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
