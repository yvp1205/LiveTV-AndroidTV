.class public final Lv/D;
.super LZ/d;
.source "SourceFile"

# interfaces
.implements Lv/p;


# instance fields
.field public final A:Lk1/c;

.field public final B:J

.field public C:I

.field public D:I

.field public E:I

.field public F:Z

.field public final G:Lv/h0;

.field public H:LL/f0;

.field public final I:Lv/o;

.field public J:Lo/G;

.field public K:Lo/z;

.field public L:Lo/n;

.field public M:Ljava/lang/Object;

.field public N:Landroid/view/Surface;

.field public O:Landroid/view/SurfaceHolder;

.field public P:Z

.field public final Q:I

.field public R:Lr/p;

.field public S:Lo/c;

.field public T:F

.field public U:Z

.field public final V:Z

.field public W:Z

.field public final X:I

.field public Y:Z

.field public Z:Lo/Y;

.field public a0:Lo/z;

.field public final b:LO/x;

.field public b0:Lv/b0;

.field public final c:Lo/G;

.field public c0:I

.field public final d:LT/L;

.field public d0:J

.field public final e:Landroid/content/Context;

.field public final f:Lv/D;

.field public final g:[Lv/f;

.field public final h:LO/w;

.field public final i:Lr/s;

.field public final j:Lv/u;

.field public final k:Lv/J;

.field public final l:Lr/j;

.field public final m:Ljava/util/concurrent/CopyOnWriteArraySet;

.field public final n:Lo/M;

.field public final o:Ljava/util/ArrayList;

.field public final p:Z

.field public final q:LL/B;

.field public final r:Lw/c;

.field public final s:Landroid/os/Looper;

.field public final t:LP/d;

.field public final u:Lr/q;

.field public final v:Lv/A;

.field public final w:Lv/B;

.field public final x:LB/f;

.field public final y:Lv/e;

.field public final z:Lk1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "media3.exoplayer"

    .line 2
    .line 3
    invoke-static {v0}, Lo/x;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>(Lv/n;)V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const-string v2, "audio"

    .line 6
    .line 7
    const-string v3, " [AndroidXMedia3/1.5.1] ["

    .line 8
    .line 9
    const-string v4, "Init "

    .line 10
    .line 11
    invoke-direct {v1}, LZ/d;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v5, LT/L;

    .line 15
    .line 16
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v5, v1, Lv/D;->d:LT/L;

    .line 20
    .line 21
    :try_start_0
    const-string v5, "ExoPlayerImpl"

    .line 22
    .line 23
    new-instance v6, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v6, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    invoke-static {v4}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    sget-object v3, Lr/w;->e:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v3, "]"

    .line 48
    .line 49
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v5, v3}, Lr/k;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v3, v0, Lv/n;->a:Landroid/content/Context;

    .line 60
    .line 61
    iget-object v4, v0, Lv/n;->r:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v5, v0, Lv/n;->g:Landroid/os/Looper;

    .line 64
    .line 65
    iget-object v6, v0, Lv/n;->b:Lr/q;

    .line 66
    .line 67
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    iput-object v7, v1, Lv/D;->e:Landroid/content/Context;

    .line 72
    .line 73
    new-instance v7, Lw/c;

    .line 74
    .line 75
    invoke-direct {v7, v6}, Lw/c;-><init>(Lr/q;)V

    .line 76
    .line 77
    .line 78
    iput-object v7, v1, Lv/D;->r:Lw/c;

    .line 79
    .line 80
    iget v7, v0, Lv/n;->h:I

    .line 81
    .line 82
    iput v7, v1, Lv/D;->X:I

    .line 83
    .line 84
    iget-object v7, v0, Lv/n;->i:Lo/c;

    .line 85
    .line 86
    iput-object v7, v1, Lv/D;->S:Lo/c;

    .line 87
    .line 88
    iget v7, v0, Lv/n;->j:I

    .line 89
    .line 90
    iput v7, v1, Lv/D;->Q:I

    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    iput-boolean v7, v1, Lv/D;->U:Z

    .line 94
    .line 95
    iget-wide v8, v0, Lv/n;->o:J

    .line 96
    .line 97
    iput-wide v8, v1, Lv/D;->B:J

    .line 98
    .line 99
    new-instance v12, Lv/A;

    .line 100
    .line 101
    invoke-direct {v12, v1}, Lv/A;-><init>(Lv/D;)V

    .line 102
    .line 103
    .line 104
    iput-object v12, v1, Lv/D;->v:Lv/A;

    .line 105
    .line 106
    new-instance v8, Lv/B;

    .line 107
    .line 108
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object v8, v1, Lv/D;->w:Lv/B;

    .line 112
    .line 113
    new-instance v11, Landroid/os/Handler;

    .line 114
    .line 115
    invoke-direct {v11, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 116
    .line 117
    .line 118
    iget-object v8, v0, Lv/n;->c:Lv/c;

    .line 119
    .line 120
    invoke-virtual {v8}, Lv/c;->get()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    move-object v10, v8

    .line 125
    check-cast v10, Lv/l;

    .line 126
    .line 127
    move-object v13, v12

    .line 128
    move-object v14, v12

    .line 129
    move-object v15, v12

    .line 130
    invoke-virtual/range {v10 .. v15}, Lv/l;->a(Landroid/os/Handler;Lv/A;Lv/A;Lv/A;Lv/A;)[Lv/f;

    .line 131
    .line 132
    .line 133
    move-result-object v8

    .line 134
    iput-object v8, v1, Lv/D;->g:[Lv/f;

    .line 135
    .line 136
    array-length v9, v8

    .line 137
    const/4 v10, 0x1

    .line 138
    if-lez v9, :cond_0

    .line 139
    .line 140
    move v9, v10

    .line 141
    goto :goto_0

    .line 142
    :cond_0
    move v9, v7

    .line 143
    :goto_0
    invoke-static {v9}, Lr/k;->g(Z)V

    .line 144
    .line 145
    .line 146
    iget-object v9, v0, Lv/n;->e:Lv/c;

    .line 147
    .line 148
    invoke-virtual {v9}, Lv/c;->get()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v9

    .line 152
    check-cast v9, LO/w;

    .line 153
    .line 154
    iput-object v9, v1, Lv/D;->h:LO/w;

    .line 155
    .line 156
    iget-object v9, v0, Lv/n;->d:LR0/h;

    .line 157
    .line 158
    invoke-interface {v9}, LR0/h;->get()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    check-cast v9, LL/B;

    .line 163
    .line 164
    iput-object v9, v1, Lv/D;->q:LL/B;

    .line 165
    .line 166
    iget-object v9, v0, Lv/n;->f:Lv/c;

    .line 167
    .line 168
    invoke-virtual {v9}, Lv/c;->get()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v9

    .line 172
    check-cast v9, LP/d;

    .line 173
    .line 174
    iput-object v9, v1, Lv/D;->t:LP/d;

    .line 175
    .line 176
    iget-boolean v9, v0, Lv/n;->k:Z

    .line 177
    .line 178
    iput-boolean v9, v1, Lv/D;->p:Z

    .line 179
    .line 180
    iget-object v9, v0, Lv/n;->l:Lv/h0;

    .line 181
    .line 182
    iput-object v9, v1, Lv/D;->G:Lv/h0;

    .line 183
    .line 184
    iput-object v5, v1, Lv/D;->s:Landroid/os/Looper;

    .line 185
    .line 186
    iput-object v6, v1, Lv/D;->u:Lr/q;

    .line 187
    .line 188
    iput-object v1, v1, Lv/D;->f:Lv/D;

    .line 189
    .line 190
    new-instance v9, Lr/j;

    .line 191
    .line 192
    new-instance v12, Lv/t;

    .line 193
    .line 194
    invoke-direct {v12, v1}, Lv/t;-><init>(Lv/D;)V

    .line 195
    .line 196
    .line 197
    invoke-direct {v9, v5, v6, v12}, Lr/j;-><init>(Landroid/os/Looper;Lr/q;Lr/h;)V

    .line 198
    .line 199
    .line 200
    iput-object v9, v1, Lv/D;->l:Lr/j;

    .line 201
    .line 202
    new-instance v5, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 203
    .line 204
    invoke-direct {v5}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 205
    .line 206
    .line 207
    iput-object v5, v1, Lv/D;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 208
    .line 209
    new-instance v5, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 212
    .line 213
    .line 214
    iput-object v5, v1, Lv/D;->o:Ljava/util/ArrayList;

    .line 215
    .line 216
    new-instance v5, LL/f0;

    .line 217
    .line 218
    invoke-direct {v5}, LL/f0;-><init>()V

    .line 219
    .line 220
    .line 221
    iput-object v5, v1, Lv/D;->H:LL/f0;

    .line 222
    .line 223
    sget-object v5, Lv/o;->a:Lv/o;

    .line 224
    .line 225
    iput-object v5, v1, Lv/D;->I:Lv/o;

    .line 226
    .line 227
    new-instance v5, LO/x;

    .line 228
    .line 229
    array-length v6, v8

    .line 230
    new-array v6, v6, [Lv/g0;

    .line 231
    .line 232
    array-length v8, v8

    .line 233
    new-array v8, v8, [LO/t;

    .line 234
    .line 235
    sget-object v9, Lo/V;->b:Lo/V;

    .line 236
    .line 237
    const/4 v12, 0x0

    .line 238
    invoke-direct {v5, v6, v8, v9, v12}, LO/x;-><init>([Lv/g0;[LO/t;Lo/V;Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    iput-object v5, v1, Lv/D;->b:LO/x;

    .line 242
    .line 243
    new-instance v5, Lo/M;

    .line 244
    .line 245
    invoke-direct {v5}, Lo/M;-><init>()V

    .line 246
    .line 247
    .line 248
    iput-object v5, v1, Lv/D;->n:Lo/M;

    .line 249
    .line 250
    new-instance v5, Landroid/util/SparseBooleanArray;

    .line 251
    .line 252
    invoke-direct {v5}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 253
    .line 254
    .line 255
    const/16 v6, 0x14

    .line 256
    .line 257
    new-array v8, v6, [I

    .line 258
    .line 259
    fill-array-data v8, :array_0

    .line 260
    .line 261
    .line 262
    move v9, v7

    .line 263
    :goto_1
    if-ge v9, v6, :cond_1

    .line 264
    .line 265
    aget v13, v8, v9

    .line 266
    .line 267
    const/4 v14, 0x0

    .line 268
    xor-int/2addr v14, v10

    .line 269
    invoke-static {v14}, Lr/k;->g(Z)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v5, v13, v10}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 273
    .line 274
    .line 275
    add-int/lit8 v9, v9, 0x1

    .line 276
    .line 277
    goto :goto_1

    .line 278
    :cond_1
    iget-object v6, v1, Lv/D;->h:LO/w;

    .line 279
    .line 280
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    const/4 v6, 0x0

    .line 284
    xor-int/2addr v6, v10

    .line 285
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 286
    .line 287
    .line 288
    const/16 v6, 0x1d

    .line 289
    .line 290
    invoke-virtual {v5, v6, v10}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 291
    .line 292
    .line 293
    new-instance v6, Lo/G;

    .line 294
    .line 295
    const/4 v8, 0x0

    .line 296
    xor-int/2addr v8, v10

    .line 297
    invoke-static {v8}, Lr/k;->g(Z)V

    .line 298
    .line 299
    .line 300
    new-instance v8, Lo/l;

    .line 301
    .line 302
    invoke-direct {v8, v5}, Lo/l;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 303
    .line 304
    .line 305
    invoke-direct {v6, v8}, Lo/G;-><init>(Lo/l;)V

    .line 306
    .line 307
    .line 308
    iput-object v6, v1, Lv/D;->c:Lo/G;

    .line 309
    .line 310
    new-instance v5, Landroid/util/SparseBooleanArray;

    .line 311
    .line 312
    invoke-direct {v5}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 313
    .line 314
    .line 315
    move v6, v7

    .line 316
    :goto_2
    iget-object v9, v8, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 317
    .line 318
    invoke-virtual {v9}, Landroid/util/SparseBooleanArray;->size()I

    .line 319
    .line 320
    .line 321
    move-result v9

    .line 322
    if-ge v6, v9, :cond_2

    .line 323
    .line 324
    invoke-virtual {v8, v6}, Lo/l;->a(I)I

    .line 325
    .line 326
    .line 327
    move-result v9

    .line 328
    const/4 v13, 0x0

    .line 329
    xor-int/2addr v13, v10

    .line 330
    invoke-static {v13}, Lr/k;->g(Z)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v5, v9, v10}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 334
    .line 335
    .line 336
    add-int/lit8 v6, v6, 0x1

    .line 337
    .line 338
    goto :goto_2

    .line 339
    :cond_2
    const/4 v6, 0x0

    .line 340
    xor-int/2addr v6, v10

    .line 341
    invoke-static {v6}, Lr/k;->g(Z)V

    .line 342
    .line 343
    .line 344
    const/4 v6, 0x4

    .line 345
    invoke-virtual {v5, v6, v10}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 346
    .line 347
    .line 348
    const/4 v8, 0x0

    .line 349
    xor-int/2addr v8, v10

    .line 350
    invoke-static {v8}, Lr/k;->g(Z)V

    .line 351
    .line 352
    .line 353
    const/16 v8, 0xa

    .line 354
    .line 355
    invoke-virtual {v5, v8, v10}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 356
    .line 357
    .line 358
    new-instance v9, Lo/G;

    .line 359
    .line 360
    const/4 v13, 0x0

    .line 361
    xor-int/2addr v13, v10

    .line 362
    invoke-static {v13}, Lr/k;->g(Z)V

    .line 363
    .line 364
    .line 365
    new-instance v13, Lo/l;

    .line 366
    .line 367
    invoke-direct {v13, v5}, Lo/l;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 368
    .line 369
    .line 370
    invoke-direct {v9, v13}, Lo/G;-><init>(Lo/l;)V

    .line 371
    .line 372
    .line 373
    iput-object v9, v1, Lv/D;->J:Lo/G;

    .line 374
    .line 375
    iget-object v5, v1, Lv/D;->u:Lr/q;

    .line 376
    .line 377
    iget-object v9, v1, Lv/D;->s:Landroid/os/Looper;

    .line 378
    .line 379
    invoke-virtual {v5, v9, v12}, Lr/q;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Lr/s;

    .line 380
    .line 381
    .line 382
    move-result-object v5

    .line 383
    iput-object v5, v1, Lv/D;->i:Lr/s;

    .line 384
    .line 385
    new-instance v5, Lv/u;

    .line 386
    .line 387
    invoke-direct {v5, v1}, Lv/u;-><init>(Lv/D;)V

    .line 388
    .line 389
    .line 390
    iput-object v5, v1, Lv/D;->j:Lv/u;

    .line 391
    .line 392
    iget-object v9, v1, Lv/D;->b:LO/x;

    .line 393
    .line 394
    invoke-static {v9}, Lv/b0;->i(LO/x;)Lv/b0;

    .line 395
    .line 396
    .line 397
    move-result-object v9

    .line 398
    iput-object v9, v1, Lv/D;->b0:Lv/b0;

    .line 399
    .line 400
    iget-object v9, v1, Lv/D;->r:Lw/c;

    .line 401
    .line 402
    iget-object v13, v1, Lv/D;->f:Lv/D;

    .line 403
    .line 404
    iget-object v14, v1, Lv/D;->s:Landroid/os/Looper;

    .line 405
    .line 406
    invoke-virtual {v9, v13, v14}, Lw/c;->K(Lv/D;Landroid/os/Looper;)V

    .line 407
    .line 408
    .line 409
    sget v9, Lr/w;->a:I

    .line 410
    .line 411
    const/16 v13, 0x1f

    .line 412
    .line 413
    if-ge v9, v13, :cond_3

    .line 414
    .line 415
    new-instance v9, Lw/j;

    .line 416
    .line 417
    invoke-direct {v9, v4}, Lw/j;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    :goto_3
    move-object/from16 v28, v9

    .line 421
    .line 422
    goto :goto_4

    .line 423
    :catchall_0
    move-exception v0

    .line 424
    goto/16 :goto_7

    .line 425
    .line 426
    :cond_3
    iget-object v9, v1, Lv/D;->e:Landroid/content/Context;

    .line 427
    .line 428
    iget-boolean v13, v0, Lv/n;->p:Z

    .line 429
    .line 430
    invoke-static {v9, v1, v13, v4}, Le1/d;->C(Landroid/content/Context;Lv/D;ZLjava/lang/String;)Lw/j;

    .line 431
    .line 432
    .line 433
    move-result-object v9

    .line 434
    goto :goto_3

    .line 435
    :goto_4
    new-instance v13, Lv/J;

    .line 436
    .line 437
    iget-object v14, v1, Lv/D;->g:[Lv/f;

    .line 438
    .line 439
    iget-object v15, v1, Lv/D;->h:LO/w;

    .line 440
    .line 441
    iget-object v4, v1, Lv/D;->b:LO/x;

    .line 442
    .line 443
    new-instance v17, Lv/k;

    .line 444
    .line 445
    invoke-direct/range {v17 .. v17}, Lv/k;-><init>()V

    .line 446
    .line 447
    .line 448
    iget-object v9, v1, Lv/D;->t:LP/d;

    .line 449
    .line 450
    iget v6, v1, Lv/D;->C:I

    .line 451
    .line 452
    iget-object v8, v1, Lv/D;->r:Lw/c;

    .line 453
    .line 454
    iget-object v12, v1, Lv/D;->G:Lv/h0;

    .line 455
    .line 456
    iget-object v10, v0, Lv/n;->m:Lv/i;

    .line 457
    .line 458
    move-object/from16 v20, v8

    .line 459
    .line 460
    iget-wide v7, v0, Lv/n;->n:J

    .line 461
    .line 462
    iget-object v0, v1, Lv/D;->s:Landroid/os/Looper;

    .line 463
    .line 464
    move-object/from16 v25, v0

    .line 465
    .line 466
    iget-object v0, v1, Lv/D;->u:Lr/q;

    .line 467
    .line 468
    move-object/from16 v26, v0

    .line 469
    .line 470
    iget-object v0, v1, Lv/D;->I:Lv/o;

    .line 471
    .line 472
    move-object/from16 v29, v0

    .line 473
    .line 474
    move-object/from16 v16, v4

    .line 475
    .line 476
    move-object/from16 v27, v5

    .line 477
    .line 478
    move/from16 v19, v6

    .line 479
    .line 480
    move-wide/from16 v23, v7

    .line 481
    .line 482
    move-object/from16 v18, v9

    .line 483
    .line 484
    move-object/from16 v22, v10

    .line 485
    .line 486
    move-object/from16 v21, v12

    .line 487
    .line 488
    invoke-direct/range {v13 .. v29}, Lv/J;-><init>([Lv/f;LO/w;LO/x;Lv/k;LP/d;ILw/c;Lv/h0;Lv/i;JLandroid/os/Looper;Lr/q;Lv/u;Lw/j;Lv/o;)V

    .line 489
    .line 490
    .line 491
    iput-object v13, v1, Lv/D;->k:Lv/J;

    .line 492
    .line 493
    const/high16 v0, 0x3f800000    # 1.0f

    .line 494
    .line 495
    iput v0, v1, Lv/D;->T:F

    .line 496
    .line 497
    const/4 v0, 0x0

    .line 498
    iput v0, v1, Lv/D;->C:I

    .line 499
    .line 500
    sget-object v0, Lo/z;->B:Lo/z;

    .line 501
    .line 502
    iput-object v0, v1, Lv/D;->K:Lo/z;

    .line 503
    .line 504
    iput-object v0, v1, Lv/D;->a0:Lo/z;

    .line 505
    .line 506
    const/4 v0, -0x1

    .line 507
    iput v0, v1, Lv/D;->c0:I

    .line 508
    .line 509
    iget-object v4, v1, Lv/D;->e:Landroid/content/Context;

    .line 510
    .line 511
    invoke-virtual {v4, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v2

    .line 515
    check-cast v2, Landroid/media/AudioManager;

    .line 516
    .line 517
    if-nez v2, :cond_4

    .line 518
    .line 519
    move v2, v0

    .line 520
    goto :goto_5

    .line 521
    :cond_4
    invoke-virtual {v2}, Landroid/media/AudioManager;->generateAudioSessionId()I

    .line 522
    .line 523
    .line 524
    move-result v2

    .line 525
    :goto_5
    sget v4, Lq/c;->b:I

    .line 526
    .line 527
    const/4 v4, 0x1

    .line 528
    iput-boolean v4, v1, Lv/D;->V:Z

    .line 529
    .line 530
    iget-object v4, v1, Lv/D;->r:Lw/c;

    .line 531
    .line 532
    iget-object v5, v1, Lv/D;->l:Lr/j;

    .line 533
    .line 534
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v5, v4}, Lr/j;->a(Ljava/lang/Object;)V

    .line 538
    .line 539
    .line 540
    iget-object v4, v1, Lv/D;->t:LP/d;

    .line 541
    .line 542
    new-instance v5, Landroid/os/Handler;

    .line 543
    .line 544
    iget-object v6, v1, Lv/D;->s:Landroid/os/Looper;

    .line 545
    .line 546
    invoke-direct {v5, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 547
    .line 548
    .line 549
    iget-object v6, v1, Lv/D;->r:Lw/c;

    .line 550
    .line 551
    check-cast v4, LP/h;

    .line 552
    .line 553
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 557
    .line 558
    .line 559
    iget-object v4, v4, LP/h;->b:LA/c;

    .line 560
    .line 561
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 562
    .line 563
    .line 564
    iget-object v4, v4, LA/c;->k:Ljava/lang/Object;

    .line 565
    .line 566
    check-cast v4, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 567
    .line 568
    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 569
    .line 570
    .line 571
    move-result-object v7

    .line 572
    :cond_5
    :goto_6
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 573
    .line 574
    .line 575
    move-result v8

    .line 576
    if-eqz v8, :cond_6

    .line 577
    .line 578
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    move-result-object v8

    .line 582
    check-cast v8, LP/c;

    .line 583
    .line 584
    iget-object v9, v8, LP/c;->b:Lw/c;

    .line 585
    .line 586
    if-ne v9, v6, :cond_5

    .line 587
    .line 588
    const/4 v9, 0x1

    .line 589
    iput-boolean v9, v8, LP/c;->c:Z

    .line 590
    .line 591
    invoke-virtual {v4, v8}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 592
    .line 593
    .line 594
    goto :goto_6

    .line 595
    :cond_6
    new-instance v7, LP/c;

    .line 596
    .line 597
    invoke-direct {v7, v5, v6}, LP/c;-><init>(Landroid/os/Handler;Lw/c;)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v4, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    iget-object v4, v1, Lv/D;->v:Lv/A;

    .line 604
    .line 605
    iget-object v5, v1, Lv/D;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 606
    .line 607
    invoke-virtual {v5, v4}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 608
    .line 609
    .line 610
    new-instance v4, LB/f;

    .line 611
    .line 612
    iget-object v5, v1, Lv/D;->v:Lv/A;

    .line 613
    .line 614
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 615
    .line 616
    .line 617
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 618
    .line 619
    .line 620
    move-result-object v6

    .line 621
    iput-object v6, v4, LB/f;->b:Ljava/lang/Object;

    .line 622
    .line 623
    new-instance v6, Lv/a;

    .line 624
    .line 625
    invoke-direct {v6, v4, v11, v5}, Lv/a;-><init>(LB/f;Landroid/os/Handler;Lv/A;)V

    .line 626
    .line 627
    .line 628
    iput-object v6, v4, LB/f;->c:Ljava/lang/Object;

    .line 629
    .line 630
    iput-object v4, v1, Lv/D;->x:LB/f;

    .line 631
    .line 632
    invoke-virtual {v4}, LB/f;->b()V

    .line 633
    .line 634
    .line 635
    new-instance v4, Lv/e;

    .line 636
    .line 637
    iget-object v5, v1, Lv/D;->v:Lv/A;

    .line 638
    .line 639
    invoke-direct {v4, v3, v11, v5}, Lv/e;-><init>(Landroid/content/Context;Landroid/os/Handler;Lv/A;)V

    .line 640
    .line 641
    .line 642
    iput-object v4, v1, Lv/D;->y:Lv/e;

    .line 643
    .line 644
    const/4 v5, 0x0

    .line 645
    invoke-virtual {v4, v5}, Lv/e;->b(Lo/c;)V

    .line 646
    .line 647
    .line 648
    new-instance v4, Lk1/c;

    .line 649
    .line 650
    const/4 v5, 0x7

    .line 651
    invoke-direct {v4, v5}, Lk1/c;-><init>(I)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 655
    .line 656
    .line 657
    iput-object v4, v1, Lv/D;->z:Lk1/c;

    .line 658
    .line 659
    new-instance v4, Lk1/c;

    .line 660
    .line 661
    invoke-direct {v4, v3}, Lk1/c;-><init>(Landroid/content/Context;)V

    .line 662
    .line 663
    .line 664
    iput-object v4, v1, Lv/D;->A:Lk1/c;

    .line 665
    .line 666
    new-instance v3, Lo/h;

    .line 667
    .line 668
    sget-object v3, Lo/Y;->d:Lo/Y;

    .line 669
    .line 670
    iput-object v3, v1, Lv/D;->Z:Lo/Y;

    .line 671
    .line 672
    sget-object v3, Lr/p;->c:Lr/p;

    .line 673
    .line 674
    iput-object v3, v1, Lv/D;->R:Lr/p;

    .line 675
    .line 676
    iget-object v3, v1, Lv/D;->h:LO/w;

    .line 677
    .line 678
    iget-object v4, v1, Lv/D;->S:Lo/c;

    .line 679
    .line 680
    invoke-virtual {v3, v4}, LO/w;->a(Lo/c;)V

    .line 681
    .line 682
    .line 683
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    const/16 v4, 0xa

    .line 688
    .line 689
    const/4 v9, 0x1

    .line 690
    invoke-virtual {v1, v9, v4, v3}, Lv/D;->w(IILjava/lang/Object;)V

    .line 691
    .line 692
    .line 693
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 694
    .line 695
    .line 696
    move-result-object v2

    .line 697
    const/4 v3, 0x2

    .line 698
    invoke-virtual {v1, v3, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 699
    .line 700
    .line 701
    iget-object v2, v1, Lv/D;->S:Lo/c;

    .line 702
    .line 703
    const/4 v4, 0x3

    .line 704
    invoke-virtual {v1, v9, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 705
    .line 706
    .line 707
    iget v2, v1, Lv/D;->Q:I

    .line 708
    .line 709
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 710
    .line 711
    .line 712
    move-result-object v2

    .line 713
    const/4 v4, 0x4

    .line 714
    invoke-virtual {v1, v3, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 715
    .line 716
    .line 717
    const/16 v30, 0x0

    .line 718
    .line 719
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 720
    .line 721
    .line 722
    move-result-object v2

    .line 723
    const/4 v4, 0x5

    .line 724
    invoke-virtual {v1, v3, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 725
    .line 726
    .line 727
    iget-boolean v2, v1, Lv/D;->U:Z

    .line 728
    .line 729
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 730
    .line 731
    .line 732
    move-result-object v2

    .line 733
    const/16 v4, 0x9

    .line 734
    .line 735
    const/4 v9, 0x1

    .line 736
    invoke-virtual {v1, v9, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 737
    .line 738
    .line 739
    iget-object v2, v1, Lv/D;->w:Lv/B;

    .line 740
    .line 741
    invoke-virtual {v1, v3, v5, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 742
    .line 743
    .line 744
    iget-object v2, v1, Lv/D;->w:Lv/B;

    .line 745
    .line 746
    const/4 v3, 0x6

    .line 747
    const/16 v4, 0x8

    .line 748
    .line 749
    invoke-virtual {v1, v3, v4, v2}, Lv/D;->w(IILjava/lang/Object;)V

    .line 750
    .line 751
    .line 752
    iget v2, v1, Lv/D;->X:I

    .line 753
    .line 754
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 755
    .line 756
    .line 757
    move-result-object v2

    .line 758
    const/16 v3, 0x10

    .line 759
    .line 760
    invoke-virtual {v1, v0, v3, v2}, Lv/D;->w(IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 761
    .line 762
    .line 763
    iget-object v0, v1, Lv/D;->d:LT/L;

    .line 764
    .line 765
    invoke-virtual {v0}, LT/L;->a()Z

    .line 766
    .line 767
    .line 768
    return-void

    .line 769
    :goto_7
    iget-object v2, v1, Lv/D;->d:LT/L;

    .line 770
    .line 771
    invoke-virtual {v2}, LT/L;->a()Z

    .line 772
    .line 773
    .line 774
    throw v0

    .line 775
    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x1e
        0x15
        0x23
        0x16
        0x18
        0x1b
        0x1c
        0x20
    .end array-data
.end method

.method public static p(Lv/b0;)J
    .locals 6

    .line 1
    new-instance v0, Lo/N;

    .line 2
    .line 3
    invoke-direct {v0}, Lo/N;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lo/M;

    .line 7
    .line 8
    invoke-direct {v1}, Lo/M;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v2, p0, Lv/b0;->a:Lo/O;

    .line 12
    .line 13
    iget-object v3, p0, Lv/b0;->b:LL/C;

    .line 14
    .line 15
    iget-object v3, v3, LL/C;->a:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {v2, v3, v1}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 18
    .line 19
    .line 20
    iget-wide v2, p0, Lv/b0;->c:J

    .line 21
    .line 22
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v4, v2, v4

    .line 28
    .line 29
    if-nez v4, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Lv/b0;->a:Lo/O;

    .line 32
    .line 33
    iget v1, v1, Lo/M;->c:I

    .line 34
    .line 35
    const-wide/16 v2, 0x0

    .line 36
    .line 37
    invoke-virtual {p0, v1, v0, v2, v3}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    iget-wide v0, p0, Lo/N;->l:J

    .line 42
    .line 43
    return-wide v0

    .line 44
    :cond_0
    iget-wide v0, v1, Lo/M;->e:J

    .line 45
    .line 46
    add-long/2addr v0, v2

    .line 47
    return-wide v0
.end method


# virtual methods
.method public final A(IIZ)V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p3, -0x1

    .line 6
    if-eq p1, p3, :cond_0

    .line 7
    .line 8
    move p3, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move p3, v0

    .line 11
    :goto_0
    if-nez p1, :cond_1

    .line 12
    .line 13
    move v0, v1

    .line 14
    :cond_1
    iget-object p1, p0, Lv/D;->b0:Lv/b0;

    .line 15
    .line 16
    iget-boolean v1, p1, Lv/b0;->l:Z

    .line 17
    .line 18
    if-ne v1, p3, :cond_2

    .line 19
    .line 20
    iget v1, p1, Lv/b0;->n:I

    .line 21
    .line 22
    if-ne v1, v0, :cond_2

    .line 23
    .line 24
    iget p1, p1, Lv/b0;->m:I

    .line 25
    .line 26
    if-ne p1, p2, :cond_2

    .line 27
    .line 28
    return-void

    .line 29
    :cond_2
    iget p1, p0, Lv/D;->D:I

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    add-int/2addr p1, v1

    .line 33
    iput p1, p0, Lv/D;->D:I

    .line 34
    .line 35
    iget-object p1, p0, Lv/D;->b0:Lv/b0;

    .line 36
    .line 37
    iget-boolean v2, p1, Lv/b0;->p:Z

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    invoke-virtual {p1}, Lv/b0;->a()Lv/b0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :cond_3
    invoke-virtual {p1, p2, v0, p3}, Lv/b0;->d(IIZ)Lv/b0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    shl-int/lit8 p1, v0, 0x4

    .line 50
    .line 51
    or-int/2addr p1, p2

    .line 52
    iget-object p2, p0, Lv/D;->k:Lv/J;

    .line 53
    .line 54
    iget-object p2, p2, Lv/J;->r:Lr/s;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lr/s;->b()Lr/r;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iget-object p2, p2, Lr/s;->a:Landroid/os/Handler;

    .line 64
    .line 65
    invoke-virtual {p2, v1, p3, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, v0, Lr/r;->a:Landroid/os/Message;

    .line 70
    .line 71
    invoke-virtual {v0}, Lr/r;->b()V

    .line 72
    .line 73
    .line 74
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    const/4 v9, -0x1

    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v6, 0x5

    .line 83
    move-object v2, p0

    .line 84
    invoke-virtual/range {v2 .. v9}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final B(Lv/b0;IZIJI)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    iget-object v3, v0, Lv/D;->b0:Lv/b0;

    .line 8
    .line 9
    iput-object v1, v0, Lv/D;->b0:Lv/b0;

    .line 10
    .line 11
    iget-object v4, v3, Lv/b0;->a:Lo/O;

    .line 12
    .line 13
    iget-object v5, v1, Lv/b0;->a:Lo/O;

    .line 14
    .line 15
    invoke-virtual {v4, v5}, Lo/O;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    iget-object v5, v0, LZ/d;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v5, Lo/N;

    .line 22
    .line 23
    iget-object v6, v0, Lv/D;->n:Lo/M;

    .line 24
    .line 25
    const/4 v7, -0x1

    .line 26
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    iget-object v9, v3, Lv/b0;->a:Lo/O;

    .line 31
    .line 32
    iget-object v10, v3, Lv/b0;->b:LL/C;

    .line 33
    .line 34
    iget-object v11, v1, Lv/b0;->a:Lo/O;

    .line 35
    .line 36
    iget-object v12, v1, Lv/b0;->b:LL/C;

    .line 37
    .line 38
    invoke-virtual {v11}, Lo/O;->p()Z

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    const/16 v16, 0x0

    .line 43
    .line 44
    const-wide/16 v14, 0x0

    .line 45
    .line 46
    const/16 v17, 0x3

    .line 47
    .line 48
    if-eqz v13, :cond_0

    .line 49
    .line 50
    invoke-virtual {v9}, Lo/O;->p()Z

    .line 51
    .line 52
    .line 53
    move-result v13

    .line 54
    if-eqz v13, :cond_0

    .line 55
    .line 56
    new-instance v5, Landroid/util/Pair;

    .line 57
    .line 58
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-direct {v5, v6, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_1

    .line 64
    .line 65
    :cond_0
    invoke-virtual {v11}, Lo/O;->p()Z

    .line 66
    .line 67
    .line 68
    move-result v13

    .line 69
    invoke-virtual {v9}, Lo/O;->p()Z

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-eq v13, v7, :cond_1

    .line 74
    .line 75
    new-instance v5, Landroid/util/Pair;

    .line 76
    .line 77
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_1
    iget-object v7, v10, LL/C;->a:Ljava/lang/Object;

    .line 88
    .line 89
    invoke-virtual {v9, v7, v6}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    iget v7, v7, Lo/M;->c:I

    .line 94
    .line 95
    invoke-virtual {v9, v7, v5, v14, v15}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    iget-object v7, v7, Lo/N;->a:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v9, v12, LL/C;->a:Ljava/lang/Object;

    .line 102
    .line 103
    invoke-virtual {v11, v9, v6}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iget v6, v6, Lo/M;->c:I

    .line 108
    .line 109
    invoke-virtual {v11, v6, v5, v14, v15}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    iget-object v5, v5, Lo/N;->a:Ljava/lang/Object;

    .line 114
    .line 115
    invoke-virtual {v7, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    if-nez v5, :cond_5

    .line 120
    .line 121
    if-eqz p3, :cond_2

    .line 122
    .line 123
    if-nez v2, :cond_2

    .line 124
    .line 125
    const/4 v5, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_2
    if-eqz p3, :cond_3

    .line 128
    .line 129
    const/4 v5, 0x1

    .line 130
    if-ne v2, v5, :cond_3

    .line 131
    .line 132
    const/4 v5, 0x2

    .line 133
    goto :goto_0

    .line 134
    :cond_3
    if-nez v4, :cond_4

    .line 135
    .line 136
    move/from16 v5, v17

    .line 137
    .line 138
    :goto_0
    new-instance v6, Landroid/util/Pair;

    .line 139
    .line 140
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    invoke-direct {v6, v7, v5}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    move-object v5, v6

    .line 150
    goto :goto_1

    .line 151
    :cond_4
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 154
    .line 155
    .line 156
    throw v1

    .line 157
    :cond_5
    if-eqz p3, :cond_6

    .line 158
    .line 159
    if-nez v2, :cond_6

    .line 160
    .line 161
    iget-wide v5, v10, LL/C;->d:J

    .line 162
    .line 163
    iget-wide v9, v12, LL/C;->d:J

    .line 164
    .line 165
    cmp-long v5, v5, v9

    .line 166
    .line 167
    if-gez v5, :cond_6

    .line 168
    .line 169
    new-instance v5, Landroid/util/Pair;

    .line 170
    .line 171
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    invoke-direct {v5, v6, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_6
    new-instance v5, Landroid/util/Pair;

    .line 182
    .line 183
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-direct {v5, v6, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :goto_1
    iget-object v6, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v6, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 193
    .line 194
    .line 195
    move-result v6

    .line 196
    iget-object v5, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v5, Ljava/lang/Integer;

    .line 199
    .line 200
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result v5

    .line 204
    if-eqz v6, :cond_8

    .line 205
    .line 206
    iget-object v8, v1, Lv/b0;->a:Lo/O;

    .line 207
    .line 208
    invoke-virtual {v8}, Lo/O;->p()Z

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    if-nez v8, :cond_7

    .line 213
    .line 214
    iget-object v8, v1, Lv/b0;->a:Lo/O;

    .line 215
    .line 216
    iget-object v9, v1, Lv/b0;->b:LL/C;

    .line 217
    .line 218
    iget-object v9, v9, LL/C;->a:Ljava/lang/Object;

    .line 219
    .line 220
    iget-object v10, v0, Lv/D;->n:Lo/M;

    .line 221
    .line 222
    invoke-virtual {v8, v9, v10}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 223
    .line 224
    .line 225
    move-result-object v8

    .line 226
    iget v8, v8, Lo/M;->c:I

    .line 227
    .line 228
    iget-object v9, v1, Lv/b0;->a:Lo/O;

    .line 229
    .line 230
    iget-object v10, v0, LZ/d;->a:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast v10, Lo/N;

    .line 233
    .line 234
    invoke-virtual {v9, v8, v10, v14, v15}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    iget-object v8, v8, Lo/N;->c:Lo/w;

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_7
    const/4 v8, 0x0

    .line 242
    :goto_2
    sget-object v9, Lo/z;->B:Lo/z;

    .line 243
    .line 244
    iput-object v9, v0, Lv/D;->a0:Lo/z;

    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_8
    const/4 v8, 0x0

    .line 248
    :goto_3
    if-nez v6, :cond_9

    .line 249
    .line 250
    iget-object v9, v3, Lv/b0;->j:Ljava/util/List;

    .line 251
    .line 252
    iget-object v10, v1, Lv/b0;->j:Ljava/util/List;

    .line 253
    .line 254
    invoke-interface {v9, v10}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v9

    .line 258
    if-nez v9, :cond_c

    .line 259
    .line 260
    :cond_9
    iget-object v9, v0, Lv/D;->a0:Lo/z;

    .line 261
    .line 262
    invoke-virtual {v9}, Lo/z;->a()Lo/y;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    iget-object v10, v1, Lv/b0;->j:Ljava/util/List;

    .line 267
    .line 268
    move/from16 v11, v16

    .line 269
    .line 270
    :goto_4
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 271
    .line 272
    .line 273
    move-result v12

    .line 274
    if-ge v11, v12, :cond_b

    .line 275
    .line 276
    invoke-interface {v10, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v12

    .line 280
    check-cast v12, Lo/B;

    .line 281
    .line 282
    move/from16 v13, v16

    .line 283
    .line 284
    :goto_5
    iget-object v7, v12, Lo/B;->j:[Lo/A;

    .line 285
    .line 286
    array-length v14, v7

    .line 287
    if-ge v13, v14, :cond_a

    .line 288
    .line 289
    aget-object v7, v7, v13

    .line 290
    .line 291
    invoke-interface {v7, v9}, Lo/A;->c(Lo/y;)V

    .line 292
    .line 293
    .line 294
    add-int/lit8 v13, v13, 0x1

    .line 295
    .line 296
    const-wide/16 v14, 0x0

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_a
    add-int/lit8 v11, v11, 0x1

    .line 300
    .line 301
    const-wide/16 v14, 0x0

    .line 302
    .line 303
    goto :goto_4

    .line 304
    :cond_b
    new-instance v7, Lo/z;

    .line 305
    .line 306
    invoke-direct {v7, v9}, Lo/z;-><init>(Lo/y;)V

    .line 307
    .line 308
    .line 309
    iput-object v7, v0, Lv/D;->a0:Lo/z;

    .line 310
    .line 311
    :cond_c
    invoke-virtual {v0}, Lv/D;->d()Lo/z;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    iget-object v9, v0, Lv/D;->K:Lo/z;

    .line 316
    .line 317
    invoke-virtual {v7, v9}, Lo/z;->equals(Ljava/lang/Object;)Z

    .line 318
    .line 319
    .line 320
    move-result v9

    .line 321
    iput-object v7, v0, Lv/D;->K:Lo/z;

    .line 322
    .line 323
    iget-boolean v7, v3, Lv/b0;->l:Z

    .line 324
    .line 325
    iget-boolean v10, v1, Lv/b0;->l:Z

    .line 326
    .line 327
    if-eq v7, v10, :cond_d

    .line 328
    .line 329
    const/4 v7, 0x1

    .line 330
    goto :goto_6

    .line 331
    :cond_d
    move/from16 v7, v16

    .line 332
    .line 333
    :goto_6
    iget v10, v3, Lv/b0;->e:I

    .line 334
    .line 335
    iget v11, v1, Lv/b0;->e:I

    .line 336
    .line 337
    if-eq v10, v11, :cond_e

    .line 338
    .line 339
    const/4 v10, 0x1

    .line 340
    goto :goto_7

    .line 341
    :cond_e
    move/from16 v10, v16

    .line 342
    .line 343
    :goto_7
    if-nez v10, :cond_f

    .line 344
    .line 345
    if-eqz v7, :cond_10

    .line 346
    .line 347
    :cond_f
    invoke-virtual {v0}, Lv/D;->C()V

    .line 348
    .line 349
    .line 350
    :cond_10
    iget-boolean v11, v3, Lv/b0;->g:Z

    .line 351
    .line 352
    iget-boolean v12, v1, Lv/b0;->g:Z

    .line 353
    .line 354
    if-eq v11, v12, :cond_11

    .line 355
    .line 356
    const/4 v11, 0x1

    .line 357
    goto :goto_8

    .line 358
    :cond_11
    move/from16 v11, v16

    .line 359
    .line 360
    :goto_8
    if-nez v4, :cond_12

    .line 361
    .line 362
    iget-object v4, v0, Lv/D;->l:Lr/j;

    .line 363
    .line 364
    new-instance v12, Lv/q;

    .line 365
    .line 366
    const/4 v13, 0x0

    .line 367
    move/from16 v14, p2

    .line 368
    .line 369
    invoke-direct {v12, v14, v13, v1}, Lv/q;-><init>(IILjava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    move/from16 v13, v16

    .line 373
    .line 374
    invoke-virtual {v4, v13, v12}, Lr/j;->c(ILr/g;)V

    .line 375
    .line 376
    .line 377
    :cond_12
    if-eqz p3, :cond_1a

    .line 378
    .line 379
    new-instance v4, Lo/M;

    .line 380
    .line 381
    invoke-direct {v4}, Lo/M;-><init>()V

    .line 382
    .line 383
    .line 384
    iget-object v12, v3, Lv/b0;->a:Lo/O;

    .line 385
    .line 386
    invoke-virtual {v12}, Lo/O;->p()Z

    .line 387
    .line 388
    .line 389
    move-result v12

    .line 390
    if-nez v12, :cond_13

    .line 391
    .line 392
    iget-object v12, v3, Lv/b0;->b:LL/C;

    .line 393
    .line 394
    iget-object v12, v12, LL/C;->a:Ljava/lang/Object;

    .line 395
    .line 396
    iget-object v13, v3, Lv/b0;->a:Lo/O;

    .line 397
    .line 398
    invoke-virtual {v13, v12, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 399
    .line 400
    .line 401
    iget v13, v4, Lo/M;->c:I

    .line 402
    .line 403
    iget-object v14, v3, Lv/b0;->a:Lo/O;

    .line 404
    .line 405
    invoke-virtual {v14, v12}, Lo/O;->b(Ljava/lang/Object;)I

    .line 406
    .line 407
    .line 408
    move-result v14

    .line 409
    iget-object v15, v3, Lv/b0;->a:Lo/O;

    .line 410
    .line 411
    move/from16 v16, v6

    .line 412
    .line 413
    iget-object v6, v0, LZ/d;->a:Ljava/lang/Object;

    .line 414
    .line 415
    check-cast v6, Lo/N;

    .line 416
    .line 417
    move/from16 v18, v9

    .line 418
    .line 419
    move/from16 v19, v10

    .line 420
    .line 421
    const-wide/16 v9, 0x0

    .line 422
    .line 423
    invoke-virtual {v15, v13, v6, v9, v10}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 424
    .line 425
    .line 426
    move-result-object v6

    .line 427
    iget-object v6, v6, Lo/N;->a:Ljava/lang/Object;

    .line 428
    .line 429
    iget-object v9, v0, LZ/d;->a:Ljava/lang/Object;

    .line 430
    .line 431
    check-cast v9, Lo/N;

    .line 432
    .line 433
    iget-object v9, v9, Lo/N;->c:Lo/w;

    .line 434
    .line 435
    move-object/from16 v21, v6

    .line 436
    .line 437
    move-object/from16 v23, v9

    .line 438
    .line 439
    move-object/from16 v24, v12

    .line 440
    .line 441
    move/from16 v22, v13

    .line 442
    .line 443
    move/from16 v25, v14

    .line 444
    .line 445
    goto :goto_9

    .line 446
    :cond_13
    move/from16 v16, v6

    .line 447
    .line 448
    move/from16 v18, v9

    .line 449
    .line 450
    move/from16 v19, v10

    .line 451
    .line 452
    move/from16 v22, p7

    .line 453
    .line 454
    const/16 v21, 0x0

    .line 455
    .line 456
    const/16 v23, 0x0

    .line 457
    .line 458
    const/16 v24, 0x0

    .line 459
    .line 460
    const/16 v25, -0x1

    .line 461
    .line 462
    :goto_9
    if-nez v2, :cond_16

    .line 463
    .line 464
    iget-object v6, v3, Lv/b0;->b:LL/C;

    .line 465
    .line 466
    invoke-virtual {v6}, LL/C;->b()Z

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    if-eqz v6, :cond_14

    .line 471
    .line 472
    iget-object v6, v3, Lv/b0;->b:LL/C;

    .line 473
    .line 474
    iget v9, v6, LL/C;->b:I

    .line 475
    .line 476
    iget v6, v6, LL/C;->c:I

    .line 477
    .line 478
    invoke-virtual {v4, v9, v6}, Lo/M;->a(II)J

    .line 479
    .line 480
    .line 481
    move-result-wide v9

    .line 482
    invoke-static {v3}, Lv/D;->p(Lv/b0;)J

    .line 483
    .line 484
    .line 485
    move-result-wide v12

    .line 486
    goto :goto_c

    .line 487
    :cond_14
    iget-object v6, v3, Lv/b0;->b:LL/C;

    .line 488
    .line 489
    iget v6, v6, LL/C;->e:I

    .line 490
    .line 491
    const/4 v9, -0x1

    .line 492
    if-eq v6, v9, :cond_15

    .line 493
    .line 494
    iget-object v4, v0, Lv/D;->b0:Lv/b0;

    .line 495
    .line 496
    invoke-static {v4}, Lv/D;->p(Lv/b0;)J

    .line 497
    .line 498
    .line 499
    move-result-wide v9

    .line 500
    :goto_a
    move-wide v12, v9

    .line 501
    goto :goto_c

    .line 502
    :cond_15
    iget-wide v9, v4, Lo/M;->e:J

    .line 503
    .line 504
    iget-wide v12, v4, Lo/M;->d:J

    .line 505
    .line 506
    :goto_b
    add-long/2addr v9, v12

    .line 507
    goto :goto_a

    .line 508
    :cond_16
    iget-object v6, v3, Lv/b0;->b:LL/C;

    .line 509
    .line 510
    invoke-virtual {v6}, LL/C;->b()Z

    .line 511
    .line 512
    .line 513
    move-result v6

    .line 514
    if-eqz v6, :cond_17

    .line 515
    .line 516
    iget-wide v9, v3, Lv/b0;->s:J

    .line 517
    .line 518
    invoke-static {v3}, Lv/D;->p(Lv/b0;)J

    .line 519
    .line 520
    .line 521
    move-result-wide v12

    .line 522
    goto :goto_c

    .line 523
    :cond_17
    iget-wide v9, v4, Lo/M;->e:J

    .line 524
    .line 525
    iget-wide v12, v3, Lv/b0;->s:J

    .line 526
    .line 527
    goto :goto_b

    .line 528
    :goto_c
    new-instance v20, Lo/I;

    .line 529
    .line 530
    invoke-static {v9, v10}, Lr/w;->V(J)J

    .line 531
    .line 532
    .line 533
    move-result-wide v26

    .line 534
    invoke-static {v12, v13}, Lr/w;->V(J)J

    .line 535
    .line 536
    .line 537
    move-result-wide v28

    .line 538
    iget-object v4, v3, Lv/b0;->b:LL/C;

    .line 539
    .line 540
    iget v6, v4, LL/C;->b:I

    .line 541
    .line 542
    iget v4, v4, LL/C;->c:I

    .line 543
    .line 544
    move/from16 v31, v4

    .line 545
    .line 546
    move/from16 v30, v6

    .line 547
    .line 548
    invoke-direct/range {v20 .. v31}, Lo/I;-><init>(Ljava/lang/Object;ILo/w;Ljava/lang/Object;IJJII)V

    .line 549
    .line 550
    .line 551
    move-object/from16 v4, v20

    .line 552
    .line 553
    iget-object v6, v0, LZ/d;->a:Ljava/lang/Object;

    .line 554
    .line 555
    check-cast v6, Lo/N;

    .line 556
    .line 557
    invoke-virtual {v0}, Lv/D;->i()I

    .line 558
    .line 559
    .line 560
    move-result v9

    .line 561
    iget-object v10, v0, Lv/D;->b0:Lv/b0;

    .line 562
    .line 563
    iget-object v10, v10, Lv/b0;->a:Lo/O;

    .line 564
    .line 565
    invoke-virtual {v10}, Lo/O;->p()Z

    .line 566
    .line 567
    .line 568
    move-result v10

    .line 569
    if-nez v10, :cond_18

    .line 570
    .line 571
    iget-object v10, v0, Lv/D;->b0:Lv/b0;

    .line 572
    .line 573
    iget-object v12, v10, Lv/b0;->b:LL/C;

    .line 574
    .line 575
    iget-object v12, v12, LL/C;->a:Ljava/lang/Object;

    .line 576
    .line 577
    iget-object v10, v10, Lv/b0;->a:Lo/O;

    .line 578
    .line 579
    iget-object v13, v0, Lv/D;->n:Lo/M;

    .line 580
    .line 581
    invoke-virtual {v10, v12, v13}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 582
    .line 583
    .line 584
    iget-object v10, v0, Lv/D;->b0:Lv/b0;

    .line 585
    .line 586
    iget-object v10, v10, Lv/b0;->a:Lo/O;

    .line 587
    .line 588
    invoke-virtual {v10, v12}, Lo/O;->b(Ljava/lang/Object;)I

    .line 589
    .line 590
    .line 591
    move-result v10

    .line 592
    iget-object v13, v0, Lv/D;->b0:Lv/b0;

    .line 593
    .line 594
    iget-object v13, v13, Lv/b0;->a:Lo/O;

    .line 595
    .line 596
    const-wide/16 v14, 0x0

    .line 597
    .line 598
    invoke-virtual {v13, v9, v6, v14, v15}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 599
    .line 600
    .line 601
    move-result-object v13

    .line 602
    iget-object v13, v13, Lo/N;->a:Ljava/lang/Object;

    .line 603
    .line 604
    iget-object v6, v6, Lo/N;->c:Lo/w;

    .line 605
    .line 606
    move-object/from16 v23, v6

    .line 607
    .line 608
    move/from16 v25, v10

    .line 609
    .line 610
    move-object/from16 v24, v12

    .line 611
    .line 612
    move-object/from16 v21, v13

    .line 613
    .line 614
    goto :goto_d

    .line 615
    :cond_18
    const/16 v21, 0x0

    .line 616
    .line 617
    const/16 v23, 0x0

    .line 618
    .line 619
    const/16 v24, 0x0

    .line 620
    .line 621
    const/16 v25, -0x1

    .line 622
    .line 623
    :goto_d
    invoke-static/range {p5 .. p6}, Lr/w;->V(J)J

    .line 624
    .line 625
    .line 626
    move-result-wide v26

    .line 627
    new-instance v20, Lo/I;

    .line 628
    .line 629
    iget-object v6, v0, Lv/D;->b0:Lv/b0;

    .line 630
    .line 631
    iget-object v6, v6, Lv/b0;->b:LL/C;

    .line 632
    .line 633
    invoke-virtual {v6}, LL/C;->b()Z

    .line 634
    .line 635
    .line 636
    move-result v6

    .line 637
    if-eqz v6, :cond_19

    .line 638
    .line 639
    iget-object v6, v0, Lv/D;->b0:Lv/b0;

    .line 640
    .line 641
    invoke-static {v6}, Lv/D;->p(Lv/b0;)J

    .line 642
    .line 643
    .line 644
    move-result-wide v12

    .line 645
    invoke-static {v12, v13}, Lr/w;->V(J)J

    .line 646
    .line 647
    .line 648
    move-result-wide v12

    .line 649
    move-wide/from16 v28, v12

    .line 650
    .line 651
    goto :goto_e

    .line 652
    :cond_19
    move-wide/from16 v28, v26

    .line 653
    .line 654
    :goto_e
    iget-object v6, v0, Lv/D;->b0:Lv/b0;

    .line 655
    .line 656
    iget-object v6, v6, Lv/b0;->b:LL/C;

    .line 657
    .line 658
    iget v10, v6, LL/C;->b:I

    .line 659
    .line 660
    iget v6, v6, LL/C;->c:I

    .line 661
    .line 662
    move/from16 v31, v6

    .line 663
    .line 664
    move/from16 v22, v9

    .line 665
    .line 666
    move/from16 v30, v10

    .line 667
    .line 668
    invoke-direct/range {v20 .. v31}, Lo/I;-><init>(Ljava/lang/Object;ILo/w;Ljava/lang/Object;IJJII)V

    .line 669
    .line 670
    .line 671
    move-object/from16 v6, v20

    .line 672
    .line 673
    iget-object v9, v0, Lv/D;->l:Lr/j;

    .line 674
    .line 675
    new-instance v10, Lv/x;

    .line 676
    .line 677
    invoke-direct {v10, v2, v4, v6}, Lv/x;-><init>(ILo/I;Lo/I;)V

    .line 678
    .line 679
    .line 680
    const/16 v2, 0xb

    .line 681
    .line 682
    invoke-virtual {v9, v2, v10}, Lr/j;->c(ILr/g;)V

    .line 683
    .line 684
    .line 685
    goto :goto_f

    .line 686
    :cond_1a
    move/from16 v16, v6

    .line 687
    .line 688
    move/from16 v18, v9

    .line 689
    .line 690
    move/from16 v19, v10

    .line 691
    .line 692
    :goto_f
    if-eqz v16, :cond_1b

    .line 693
    .line 694
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 695
    .line 696
    new-instance v4, Lv/q;

    .line 697
    .line 698
    const/4 v6, 0x1

    .line 699
    invoke-direct {v4, v5, v6, v8}, Lv/q;-><init>(IILjava/lang/Object;)V

    .line 700
    .line 701
    .line 702
    const/4 v5, 0x1

    .line 703
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 704
    .line 705
    .line 706
    :cond_1b
    iget-object v2, v3, Lv/b0;->f:Lv/m;

    .line 707
    .line 708
    iget-object v4, v1, Lv/b0;->f:Lv/m;

    .line 709
    .line 710
    if-eq v2, v4, :cond_1c

    .line 711
    .line 712
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 713
    .line 714
    new-instance v4, Lv/r;

    .line 715
    .line 716
    const/4 v5, 0x7

    .line 717
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 718
    .line 719
    .line 720
    const/16 v5, 0xa

    .line 721
    .line 722
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 723
    .line 724
    .line 725
    iget-object v2, v1, Lv/b0;->f:Lv/m;

    .line 726
    .line 727
    if-eqz v2, :cond_1c

    .line 728
    .line 729
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 730
    .line 731
    new-instance v4, Lv/r;

    .line 732
    .line 733
    const/16 v6, 0x8

    .line 734
    .line 735
    invoke-direct {v4, v1, v6}, Lv/r;-><init>(Lv/b0;I)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 739
    .line 740
    .line 741
    :cond_1c
    iget-object v2, v3, Lv/b0;->i:LO/x;

    .line 742
    .line 743
    iget-object v4, v1, Lv/b0;->i:LO/x;

    .line 744
    .line 745
    if-eq v2, v4, :cond_1d

    .line 746
    .line 747
    iget-object v2, v0, Lv/D;->h:LO/w;

    .line 748
    .line 749
    iget-object v4, v4, LO/x;->e:Ljava/lang/Object;

    .line 750
    .line 751
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 752
    .line 753
    .line 754
    check-cast v4, LO/v;

    .line 755
    .line 756
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 757
    .line 758
    new-instance v4, Lv/r;

    .line 759
    .line 760
    const/16 v5, 0x9

    .line 761
    .line 762
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 763
    .line 764
    .line 765
    const/4 v5, 0x2

    .line 766
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 767
    .line 768
    .line 769
    :cond_1d
    if-nez v18, :cond_1e

    .line 770
    .line 771
    iget-object v2, v0, Lv/D;->K:Lo/z;

    .line 772
    .line 773
    iget-object v4, v0, Lv/D;->l:Lr/j;

    .line 774
    .line 775
    new-instance v5, LE/w;

    .line 776
    .line 777
    const/16 v6, 0xd

    .line 778
    .line 779
    invoke-direct {v5, v2, v6}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 780
    .line 781
    .line 782
    const/16 v2, 0xe

    .line 783
    .line 784
    invoke-virtual {v4, v2, v5}, Lr/j;->c(ILr/g;)V

    .line 785
    .line 786
    .line 787
    :cond_1e
    if-eqz v11, :cond_1f

    .line 788
    .line 789
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 790
    .line 791
    new-instance v4, Lv/r;

    .line 792
    .line 793
    const/4 v5, 0x0

    .line 794
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 795
    .line 796
    .line 797
    move/from16 v5, v17

    .line 798
    .line 799
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 800
    .line 801
    .line 802
    :cond_1f
    if-nez v19, :cond_20

    .line 803
    .line 804
    if-eqz v7, :cond_21

    .line 805
    .line 806
    :cond_20
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 807
    .line 808
    new-instance v4, Lv/r;

    .line 809
    .line 810
    const/4 v5, 0x1

    .line 811
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 812
    .line 813
    .line 814
    const/4 v9, -0x1

    .line 815
    invoke-virtual {v2, v9, v4}, Lr/j;->c(ILr/g;)V

    .line 816
    .line 817
    .line 818
    :cond_21
    if-eqz v19, :cond_22

    .line 819
    .line 820
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 821
    .line 822
    new-instance v4, Lv/r;

    .line 823
    .line 824
    const/4 v5, 0x2

    .line 825
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 826
    .line 827
    .line 828
    const/4 v5, 0x4

    .line 829
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 830
    .line 831
    .line 832
    :cond_22
    if-nez v7, :cond_23

    .line 833
    .line 834
    iget v2, v3, Lv/b0;->m:I

    .line 835
    .line 836
    iget v4, v1, Lv/b0;->m:I

    .line 837
    .line 838
    if-eq v2, v4, :cond_24

    .line 839
    .line 840
    :cond_23
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 841
    .line 842
    new-instance v4, Lv/r;

    .line 843
    .line 844
    const/4 v5, 0x3

    .line 845
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 846
    .line 847
    .line 848
    const/4 v5, 0x5

    .line 849
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 850
    .line 851
    .line 852
    :cond_24
    iget v2, v3, Lv/b0;->n:I

    .line 853
    .line 854
    iget v4, v1, Lv/b0;->n:I

    .line 855
    .line 856
    if-eq v2, v4, :cond_25

    .line 857
    .line 858
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 859
    .line 860
    new-instance v4, Lv/r;

    .line 861
    .line 862
    const/4 v5, 0x4

    .line 863
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 864
    .line 865
    .line 866
    const/4 v5, 0x6

    .line 867
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 868
    .line 869
    .line 870
    :cond_25
    invoke-virtual {v3}, Lv/b0;->k()Z

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    invoke-virtual {v1}, Lv/b0;->k()Z

    .line 875
    .line 876
    .line 877
    move-result v4

    .line 878
    if-eq v2, v4, :cond_26

    .line 879
    .line 880
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 881
    .line 882
    new-instance v4, Lv/r;

    .line 883
    .line 884
    const/4 v5, 0x5

    .line 885
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 886
    .line 887
    .line 888
    const/4 v5, 0x7

    .line 889
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 890
    .line 891
    .line 892
    :cond_26
    iget-object v2, v3, Lv/b0;->o:Lo/F;

    .line 893
    .line 894
    iget-object v4, v1, Lv/b0;->o:Lo/F;

    .line 895
    .line 896
    invoke-virtual {v2, v4}, Lo/F;->equals(Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result v2

    .line 900
    if-nez v2, :cond_27

    .line 901
    .line 902
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 903
    .line 904
    new-instance v4, Lv/r;

    .line 905
    .line 906
    const/4 v5, 0x6

    .line 907
    invoke-direct {v4, v1, v5}, Lv/r;-><init>(Lv/b0;I)V

    .line 908
    .line 909
    .line 910
    const/16 v5, 0xc

    .line 911
    .line 912
    invoke-virtual {v2, v5, v4}, Lr/j;->c(ILr/g;)V

    .line 913
    .line 914
    .line 915
    :cond_27
    invoke-virtual {v0}, Lv/D;->z()V

    .line 916
    .line 917
    .line 918
    iget-object v2, v0, Lv/D;->l:Lr/j;

    .line 919
    .line 920
    invoke-virtual {v2}, Lr/j;->b()V

    .line 921
    .line 922
    .line 923
    iget-boolean v2, v3, Lv/b0;->p:Z

    .line 924
    .line 925
    iget-boolean v1, v1, Lv/b0;->p:Z

    .line 926
    .line 927
    if-eq v2, v1, :cond_28

    .line 928
    .line 929
    iget-object v1, v0, Lv/D;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 930
    .line 931
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 932
    .line 933
    .line 934
    move-result-object v1

    .line 935
    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 936
    .line 937
    .line 938
    move-result v2

    .line 939
    if-eqz v2, :cond_28

    .line 940
    .line 941
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 942
    .line 943
    .line 944
    move-result-object v2

    .line 945
    check-cast v2, Lv/A;

    .line 946
    .line 947
    iget-object v2, v2, Lv/A;->a:Lv/D;

    .line 948
    .line 949
    invoke-virtual {v2}, Lv/D;->C()V

    .line 950
    .line 951
    .line 952
    goto :goto_10

    .line 953
    :cond_28
    return-void
.end method

.method public final C()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    iget v0, v0, Lv/b0;->e:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    iget-object v2, p0, Lv/D;->A:Lk1/c;

    .line 10
    .line 11
    iget-object v3, p0, Lv/D;->z:Lk1/c;

    .line 12
    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 28
    .line 29
    .line 30
    throw v0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 35
    .line 36
    iget-boolean v0, v0, Lv/b0;->p:Z

    .line 37
    .line 38
    invoke-virtual {p0}, Lv/D;->o()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lv/D;->o()Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    :goto_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    :goto_1
    return-void
.end method

.method public final D()V
    .locals 5

    .line 1
    iget-object v0, p0, Lv/D;->d:LT/L;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    :try_start_0
    iget-boolean v2, v0, LT/L;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_3

    .line 16
    :catch_0
    move v1, v3

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :try_start_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 25
    .line 26
    .line 27
    :cond_1
    monitor-exit v0

    .line 28
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lv/D;->s:Landroid/os/Looper;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eq v0, v1, :cond_4

    .line 39
    .line 40
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, p0, Lv/D;->s:Landroid/os/Looper;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    sget v2, Lr/w;->a:I

    .line 59
    .line 60
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 61
    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v4, "Player is accessed on the wrong thread.\nCurrent thread: \'"

    .line 65
    .line 66
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v0, "\'\nExpected thread: \'"

    .line 73
    .line 74
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v0, "\'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread"

    .line 81
    .line 82
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iget-boolean v1, p0, Lv/D;->V:Z

    .line 90
    .line 91
    if-nez v1, :cond_3

    .line 92
    .line 93
    const-string v1, "ExoPlayerImpl"

    .line 94
    .line 95
    iget-boolean v2, p0, Lv/D;->W:Z

    .line 96
    .line 97
    if-eqz v2, :cond_2

    .line 98
    .line 99
    const/4 v2, 0x0

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 102
    .line 103
    invoke-direct {v2}, Ljava/lang/IllegalStateException;-><init>()V

    .line 104
    .line 105
    .line 106
    :goto_1
    invoke-static {v1, v0, v2}, Lr/k;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    iput-boolean v3, p0, Lv/D;->W:Z

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 113
    .line 114
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v1

    .line 118
    :cond_4
    :goto_2
    return-void

    .line 119
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 120
    throw v1
.end method

.method public final c(JI)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    if-ne p3, v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    if-ltz p3, :cond_1

    .line 10
    .line 11
    move v2, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    :goto_0
    invoke-static {v2}, Lr/k;->c(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v2, p0, Lv/D;->b0:Lv/b0;

    .line 18
    .line 19
    iget-object v2, v2, Lv/b0;->a:Lo/O;

    .line 20
    .line 21
    invoke-virtual {v2}, Lo/O;->p()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    invoke-virtual {v2}, Lo/O;->o()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-lt p3, v3, :cond_2

    .line 32
    .line 33
    :goto_1
    return-void

    .line 34
    :cond_2
    iget-object v3, p0, Lv/D;->r:Lw/c;

    .line 35
    .line 36
    iget-boolean v4, v3, Lw/c;->i:Z

    .line 37
    .line 38
    if-nez v4, :cond_3

    .line 39
    .line 40
    invoke-virtual {v3}, Lw/c;->E()Lw/a;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    iput-boolean v1, v3, Lw/c;->i:Z

    .line 45
    .line 46
    new-instance v5, Lv/t;

    .line 47
    .line 48
    const/16 v6, 0x1b

    .line 49
    .line 50
    invoke-direct {v5, v6}, Lv/t;-><init>(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v4, v0, v5}, Lw/c;->J(Lw/a;ILr/g;)V

    .line 54
    .line 55
    .line 56
    :cond_3
    iget v0, p0, Lv/D;->D:I

    .line 57
    .line 58
    add-int/2addr v0, v1

    .line 59
    iput v0, p0, Lv/D;->D:I

    .line 60
    .line 61
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_4

    .line 66
    .line 67
    const-string p1, "ExoPlayerImpl"

    .line 68
    .line 69
    const-string p2, "seekTo ignored because an ad is playing"

    .line 70
    .line 71
    invoke-static {p1, p2}, Lr/k;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance p1, Lv/G;

    .line 75
    .line 76
    iget-object p2, p0, Lv/D;->b0:Lv/b0;

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lv/G;-><init>(Lv/b0;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1}, Lv/G;->c(I)V

    .line 82
    .line 83
    .line 84
    iget-object p2, p0, Lv/D;->j:Lv/u;

    .line 85
    .line 86
    iget-object p2, p2, Lv/u;->j:Lv/D;

    .line 87
    .line 88
    iget-object p3, p2, Lv/D;->i:Lr/s;

    .line 89
    .line 90
    new-instance v0, LB/p;

    .line 91
    .line 92
    const/16 v1, 0xa

    .line 93
    .line 94
    invoke-direct {v0, v1, p2, p1}, LB/p;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p3, v0}, Lr/s;->c(Ljava/lang/Runnable;)Z

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :cond_4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 102
    .line 103
    iget v1, v0, Lv/b0;->e:I

    .line 104
    .line 105
    const/4 v3, 0x3

    .line 106
    if-eq v1, v3, :cond_5

    .line 107
    .line 108
    const/4 v4, 0x4

    .line 109
    if-ne v1, v4, :cond_6

    .line 110
    .line 111
    invoke-virtual {v2}, Lo/O;->p()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    :cond_5
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 118
    .line 119
    const/4 v1, 0x2

    .line 120
    invoke-virtual {v0, v1}, Lv/b0;->g(I)Lv/b0;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :cond_6
    invoke-virtual {p0}, Lv/D;->i()I

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    invoke-virtual {p0, v2, p3, p1, p2}, Lv/D;->s(Lo/O;IJ)Landroid/util/Pair;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {p0, v0, v2, v1}, Lv/D;->r(Lv/b0;Lo/O;Landroid/util/Pair;)Lv/b0;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-static {p1, p2}, Lr/w;->J(J)J

    .line 137
    .line 138
    .line 139
    move-result-wide p1

    .line 140
    iget-object v0, p0, Lv/D;->k:Lv/J;

    .line 141
    .line 142
    iget-object v0, v0, Lv/J;->r:Lr/s;

    .line 143
    .line 144
    new-instance v1, Lv/I;

    .line 145
    .line 146
    invoke-direct {v1, v2, p3, p1, p2}, Lv/I;-><init>(Lo/O;IJ)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v3, v1}, Lr/s;->a(ILjava/lang/Object;)Lr/r;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lr/r;->b()V

    .line 154
    .line 155
    .line 156
    const/4 v8, 0x1

    .line 157
    invoke-virtual {p0, v5}, Lv/D;->k(Lv/b0;)J

    .line 158
    .line 159
    .line 160
    move-result-wide v9

    .line 161
    const/4 v6, 0x0

    .line 162
    const/4 v7, 0x1

    .line 163
    move-object v4, p0

    .line 164
    invoke-virtual/range {v4 .. v11}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final d()Lo/z;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lv/D;->l()Lo/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lv/D;->a0:Lo/z;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lv/D;->i()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LZ/d;->a:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lo/N;

    .line 21
    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2, v3, v4}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v0, v0, Lo/N;->c:Lo/w;

    .line 29
    .line 30
    iget-object v1, p0, Lv/D;->a0:Lo/z;

    .line 31
    .line 32
    invoke-virtual {v1}, Lo/z;->a()Lo/y;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v0, v0, Lo/w;->d:Lo/z;

    .line 37
    .line 38
    if-nez v0, :cond_1

    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    iget-object v2, v0, Lo/z;->A:LS0/I;

    .line 43
    .line 44
    iget-object v3, v0, Lo/z;->f:[B

    .line 45
    .line 46
    iget-object v4, v0, Lo/z;->a:Ljava/lang/CharSequence;

    .line 47
    .line 48
    if-eqz v4, :cond_2

    .line 49
    .line 50
    iput-object v4, v1, Lo/y;->a:Ljava/lang/CharSequence;

    .line 51
    .line 52
    :cond_2
    iget-object v4, v0, Lo/z;->b:Ljava/lang/CharSequence;

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    iput-object v4, v1, Lo/y;->b:Ljava/lang/CharSequence;

    .line 57
    .line 58
    :cond_3
    iget-object v4, v0, Lo/z;->c:Ljava/lang/CharSequence;

    .line 59
    .line 60
    if-eqz v4, :cond_4

    .line 61
    .line 62
    iput-object v4, v1, Lo/y;->c:Ljava/lang/CharSequence;

    .line 63
    .line 64
    :cond_4
    iget-object v4, v0, Lo/z;->d:Ljava/lang/CharSequence;

    .line 65
    .line 66
    if-eqz v4, :cond_5

    .line 67
    .line 68
    iput-object v4, v1, Lo/y;->d:Ljava/lang/CharSequence;

    .line 69
    .line 70
    :cond_5
    iget-object v4, v0, Lo/z;->e:Ljava/lang/CharSequence;

    .line 71
    .line 72
    if-eqz v4, :cond_6

    .line 73
    .line 74
    iput-object v4, v1, Lo/y;->e:Ljava/lang/CharSequence;

    .line 75
    .line 76
    :cond_6
    if-eqz v3, :cond_8

    .line 77
    .line 78
    iget-object v4, v0, Lo/z;->g:Ljava/lang/Integer;

    .line 79
    .line 80
    if-nez v3, :cond_7

    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    goto :goto_0

    .line 84
    :cond_7
    invoke-virtual {v3}, [B->clone()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    check-cast v3, [B

    .line 89
    .line 90
    :goto_0
    iput-object v3, v1, Lo/y;->f:[B

    .line 91
    .line 92
    iput-object v4, v1, Lo/y;->g:Ljava/lang/Integer;

    .line 93
    .line 94
    :cond_8
    iget-object v3, v0, Lo/z;->h:Ljava/lang/Integer;

    .line 95
    .line 96
    if-eqz v3, :cond_9

    .line 97
    .line 98
    iput-object v3, v1, Lo/y;->h:Ljava/lang/Integer;

    .line 99
    .line 100
    :cond_9
    iget-object v3, v0, Lo/z;->i:Ljava/lang/Integer;

    .line 101
    .line 102
    if-eqz v3, :cond_a

    .line 103
    .line 104
    iput-object v3, v1, Lo/y;->i:Ljava/lang/Integer;

    .line 105
    .line 106
    :cond_a
    iget-object v3, v0, Lo/z;->j:Ljava/lang/Integer;

    .line 107
    .line 108
    if-eqz v3, :cond_b

    .line 109
    .line 110
    iput-object v3, v1, Lo/y;->j:Ljava/lang/Integer;

    .line 111
    .line 112
    :cond_b
    iget-object v3, v0, Lo/z;->k:Ljava/lang/Boolean;

    .line 113
    .line 114
    if-eqz v3, :cond_c

    .line 115
    .line 116
    iput-object v3, v1, Lo/y;->k:Ljava/lang/Boolean;

    .line 117
    .line 118
    :cond_c
    iget-object v3, v0, Lo/z;->l:Ljava/lang/Integer;

    .line 119
    .line 120
    if-eqz v3, :cond_d

    .line 121
    .line 122
    iput-object v3, v1, Lo/y;->l:Ljava/lang/Integer;

    .line 123
    .line 124
    :cond_d
    iget-object v3, v0, Lo/z;->m:Ljava/lang/Integer;

    .line 125
    .line 126
    if-eqz v3, :cond_e

    .line 127
    .line 128
    iput-object v3, v1, Lo/y;->l:Ljava/lang/Integer;

    .line 129
    .line 130
    :cond_e
    iget-object v3, v0, Lo/z;->n:Ljava/lang/Integer;

    .line 131
    .line 132
    if-eqz v3, :cond_f

    .line 133
    .line 134
    iput-object v3, v1, Lo/y;->m:Ljava/lang/Integer;

    .line 135
    .line 136
    :cond_f
    iget-object v3, v0, Lo/z;->o:Ljava/lang/Integer;

    .line 137
    .line 138
    if-eqz v3, :cond_10

    .line 139
    .line 140
    iput-object v3, v1, Lo/y;->n:Ljava/lang/Integer;

    .line 141
    .line 142
    :cond_10
    iget-object v3, v0, Lo/z;->p:Ljava/lang/Integer;

    .line 143
    .line 144
    if-eqz v3, :cond_11

    .line 145
    .line 146
    iput-object v3, v1, Lo/y;->o:Ljava/lang/Integer;

    .line 147
    .line 148
    :cond_11
    iget-object v3, v0, Lo/z;->q:Ljava/lang/Integer;

    .line 149
    .line 150
    if-eqz v3, :cond_12

    .line 151
    .line 152
    iput-object v3, v1, Lo/y;->p:Ljava/lang/Integer;

    .line 153
    .line 154
    :cond_12
    iget-object v3, v0, Lo/z;->r:Ljava/lang/Integer;

    .line 155
    .line 156
    if-eqz v3, :cond_13

    .line 157
    .line 158
    iput-object v3, v1, Lo/y;->q:Ljava/lang/Integer;

    .line 159
    .line 160
    :cond_13
    iget-object v3, v0, Lo/z;->s:Ljava/lang/CharSequence;

    .line 161
    .line 162
    if-eqz v3, :cond_14

    .line 163
    .line 164
    iput-object v3, v1, Lo/y;->r:Ljava/lang/CharSequence;

    .line 165
    .line 166
    :cond_14
    iget-object v3, v0, Lo/z;->t:Ljava/lang/CharSequence;

    .line 167
    .line 168
    if-eqz v3, :cond_15

    .line 169
    .line 170
    iput-object v3, v1, Lo/y;->s:Ljava/lang/CharSequence;

    .line 171
    .line 172
    :cond_15
    iget-object v3, v0, Lo/z;->u:Ljava/lang/CharSequence;

    .line 173
    .line 174
    if-eqz v3, :cond_16

    .line 175
    .line 176
    iput-object v3, v1, Lo/y;->t:Ljava/lang/CharSequence;

    .line 177
    .line 178
    :cond_16
    iget-object v3, v0, Lo/z;->v:Ljava/lang/Integer;

    .line 179
    .line 180
    if-eqz v3, :cond_17

    .line 181
    .line 182
    iput-object v3, v1, Lo/y;->u:Ljava/lang/Integer;

    .line 183
    .line 184
    :cond_17
    iget-object v3, v0, Lo/z;->w:Ljava/lang/Integer;

    .line 185
    .line 186
    if-eqz v3, :cond_18

    .line 187
    .line 188
    iput-object v3, v1, Lo/y;->v:Ljava/lang/Integer;

    .line 189
    .line 190
    :cond_18
    iget-object v3, v0, Lo/z;->x:Ljava/lang/CharSequence;

    .line 191
    .line 192
    if-eqz v3, :cond_19

    .line 193
    .line 194
    iput-object v3, v1, Lo/y;->w:Ljava/lang/CharSequence;

    .line 195
    .line 196
    :cond_19
    iget-object v3, v0, Lo/z;->y:Ljava/lang/CharSequence;

    .line 197
    .line 198
    if-eqz v3, :cond_1a

    .line 199
    .line 200
    iput-object v3, v1, Lo/y;->x:Ljava/lang/CharSequence;

    .line 201
    .line 202
    :cond_1a
    iget-object v0, v0, Lo/z;->z:Ljava/lang/Integer;

    .line 203
    .line 204
    if-eqz v0, :cond_1b

    .line 205
    .line 206
    iput-object v0, v1, Lo/y;->y:Ljava/lang/Integer;

    .line 207
    .line 208
    :cond_1b
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-nez v0, :cond_1c

    .line 213
    .line 214
    invoke-static {v2}, LS0/I;->j(Ljava/util/Collection;)LS0/I;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iput-object v0, v1, Lo/y;->z:LS0/I;

    .line 219
    .line 220
    :cond_1c
    :goto_1
    new-instance v0, Lo/z;

    .line 221
    .line 222
    invoke-direct {v0, v1}, Lo/z;-><init>(Lo/y;)V

    .line 223
    .line 224
    .line 225
    return-object v0
.end method

.method public final e()J
    .locals 5

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 11
    .line 12
    iget-object v1, v0, Lv/b0;->k:LL/C;

    .line 13
    .line 14
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 23
    .line 24
    iget-wide v0, v0, Lv/b0;->q:J

    .line 25
    .line 26
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    invoke-virtual {p0}, Lv/D;->n()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 40
    .line 41
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 42
    .line 43
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-wide v0, p0, Lv/D;->d0:J

    .line 50
    .line 51
    return-wide v0

    .line 52
    :cond_2
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 53
    .line 54
    iget-object v1, v0, Lv/b0;->k:LL/C;

    .line 55
    .line 56
    iget-wide v1, v1, LL/C;->d:J

    .line 57
    .line 58
    iget-object v3, v0, Lv/b0;->b:LL/C;

    .line 59
    .line 60
    iget-wide v3, v3, LL/C;->d:J

    .line 61
    .line 62
    cmp-long v1, v1, v3

    .line 63
    .line 64
    const-wide/16 v2, 0x0

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 69
    .line 70
    invoke-virtual {p0}, Lv/D;->i()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    iget-object v4, p0, LZ/d;->a:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v4, Lo/N;

    .line 77
    .line 78
    invoke-virtual {v0, v1, v4, v2, v3}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget-wide v0, v0, Lo/N;->m:J

    .line 83
    .line 84
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    return-wide v0

    .line 89
    :cond_3
    iget-wide v0, v0, Lv/b0;->q:J

    .line 90
    .line 91
    iget-object v4, p0, Lv/D;->b0:Lv/b0;

    .line 92
    .line 93
    iget-object v4, v4, Lv/b0;->k:LL/C;

    .line 94
    .line 95
    invoke-virtual {v4}, LL/C;->b()Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_4

    .line 100
    .line 101
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 102
    .line 103
    iget-object v1, v0, Lv/b0;->a:Lo/O;

    .line 104
    .line 105
    iget-object v0, v0, Lv/b0;->k:LL/C;

    .line 106
    .line 107
    iget-object v0, v0, LL/C;->a:Ljava/lang/Object;

    .line 108
    .line 109
    iget-object v4, p0, Lv/D;->n:Lo/M;

    .line 110
    .line 111
    invoke-virtual {v1, v0, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iget-object v1, p0, Lv/D;->b0:Lv/b0;

    .line 116
    .line 117
    iget-object v1, v1, Lv/b0;->k:LL/C;

    .line 118
    .line 119
    iget v1, v1, LL/C;->b:I

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Lo/M;->d(I)J

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_4
    move-wide v2, v0

    .line 126
    :goto_0
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 127
    .line 128
    iget-object v1, v0, Lv/b0;->a:Lo/O;

    .line 129
    .line 130
    iget-object v0, v0, Lv/b0;->k:LL/C;

    .line 131
    .line 132
    iget-object v0, v0, LL/C;->a:Ljava/lang/Object;

    .line 133
    .line 134
    iget-object v4, p0, Lv/D;->n:Lo/M;

    .line 135
    .line 136
    invoke-virtual {v1, v0, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 137
    .line 138
    .line 139
    iget-wide v0, v4, Lo/M;->e:J

    .line 140
    .line 141
    add-long/2addr v2, v0

    .line 142
    invoke-static {v2, v3}, Lr/w;->V(J)J

    .line 143
    .line 144
    .line 145
    move-result-wide v0

    .line 146
    return-wide v0
.end method

.method public final f(Lv/b0;)J
    .locals 7

    .line 1
    iget-object v0, p1, Lv/b0;->b:LL/C;

    .line 2
    .line 3
    iget-wide v1, p1, Lv/b0;->c:J

    .line 4
    .line 5
    iget-object v3, p1, Lv/b0;->a:Lo/O;

    .line 6
    .line 7
    invoke-virtual {v0}, LL/C;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p1, Lv/b0;->b:LL/C;

    .line 14
    .line 15
    iget-object v0, v0, LL/C;->a:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v4, p0, Lv/D;->n:Lo/M;

    .line 18
    .line 19
    invoke-virtual {v3, v0, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 20
    .line 21
    .line 22
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmp-long v0, v1, v5

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Lv/D;->m(Lv/b0;)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, LZ/d;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lo/N;

    .line 38
    .line 39
    const-wide/16 v1, 0x0

    .line 40
    .line 41
    invoke-virtual {v3, p1, v0, v1, v2}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-wide v0, p1, Lo/N;->l:J

    .line 46
    .line 47
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    return-wide v0

    .line 52
    :cond_0
    iget-wide v3, v4, Lo/M;->e:J

    .line 53
    .line 54
    invoke-static {v3, v4}, Lr/w;->V(J)J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-static {v1, v2}, Lr/w;->V(J)J

    .line 59
    .line 60
    .line 61
    move-result-wide v0

    .line 62
    add-long/2addr v0, v3

    .line 63
    return-wide v0

    .line 64
    :cond_1
    invoke-virtual {p0, p1}, Lv/D;->k(Lv/b0;)J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    return-wide v0
.end method

.method public final g()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 11
    .line 12
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 13
    .line 14
    iget v0, v0, LL/C;->b:I

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, -0x1

    .line 18
    return v0
.end method

.method public final h()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 11
    .line 12
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 13
    .line 14
    iget v0, v0, LL/C;->c:I

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, -0x1

    .line 18
    return v0
.end method

.method public final i()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lv/D;->m(Lv/b0;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :cond_0
    return v0
.end method

.method public final j()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lv/D;->k(Lv/b0;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final k(Lv/b0;)J
    .locals 4

    .line 1
    iget-object v0, p1, Lv/b0;->a:Lo/O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lv/D;->d0:J

    .line 10
    .line 11
    invoke-static {v0, v1}, Lr/w;->J(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    iget-boolean v0, p1, Lv/b0;->p:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Lv/b0;->j()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-wide v0, p1, Lv/b0;->s:J

    .line 26
    .line 27
    :goto_0
    iget-object v2, p1, Lv/b0;->b:LL/C;

    .line 28
    .line 29
    invoke-virtual {v2}, LL/C;->b()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    return-wide v0

    .line 36
    :cond_2
    iget-object v2, p1, Lv/b0;->a:Lo/O;

    .line 37
    .line 38
    iget-object p1, p1, Lv/b0;->b:LL/C;

    .line 39
    .line 40
    iget-object p1, p1, LL/C;->a:Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v3, p0, Lv/D;->n:Lo/M;

    .line 43
    .line 44
    invoke-virtual {v2, p1, v3}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 45
    .line 46
    .line 47
    iget-wide v2, v3, Lo/M;->e:J

    .line 48
    .line 49
    add-long/2addr v0, v2

    .line 50
    return-wide v0
.end method

.method public final l()Lo/O;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 7
    .line 8
    return-object v0
.end method

.method public final m(Lv/b0;)I
    .locals 2

    .line 1
    iget-object v0, p1, Lv/b0;->a:Lo/O;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lv/D;->c0:I

    .line 10
    .line 11
    return p1

    .line 12
    :cond_0
    iget-object v0, p1, Lv/b0;->a:Lo/O;

    .line 13
    .line 14
    iget-object p1, p1, Lv/b0;->b:LL/C;

    .line 15
    .line 16
    iget-object p1, p1, LL/C;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v1, p0, Lv/D;->n:Lo/M;

    .line 19
    .line 20
    invoke-virtual {v0, p1, v1}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget p1, p1, Lo/M;->c:I

    .line 25
    .line 26
    return p1
.end method

.method public final n()J
    .locals 5

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->q()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 11
    .line 12
    iget-object v1, v0, Lv/b0;->b:LL/C;

    .line 13
    .line 14
    iget-object v0, v0, Lv/b0;->a:Lo/O;

    .line 15
    .line 16
    iget-object v2, v1, LL/C;->a:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object v3, p0, Lv/D;->n:Lo/M;

    .line 19
    .line 20
    invoke-virtual {v0, v2, v3}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 21
    .line 22
    .line 23
    iget v0, v1, LL/C;->b:I

    .line 24
    .line 25
    iget v1, v1, LL/C;->c:I

    .line 26
    .line 27
    invoke-virtual {v3, v0, v1}, Lo/M;->a(II)J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    return-wide v0

    .line 36
    :cond_0
    invoke-virtual {p0}, Lv/D;->l()Lo/O;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lo/O;->p()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    return-wide v0

    .line 52
    :cond_1
    invoke-virtual {p0}, Lv/D;->i()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    iget-object v2, p0, LZ/d;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v2, Lo/N;

    .line 59
    .line 60
    const-wide/16 v3, 0x0

    .line 61
    .line 62
    invoke-virtual {v0, v1, v2, v3, v4}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-wide v0, v0, Lo/N;->m:J

    .line 67
    .line 68
    invoke-static {v0, v1}, Lr/w;->V(J)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    return-wide v0
.end method

.method public final o()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    iget-boolean v0, v0, Lv/b0;->l:Z

    .line 7
    .line 8
    return v0
.end method

.method public final q()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 5
    .line 6
    iget-object v0, v0, Lv/b0;->b:LL/C;

    .line 7
    .line 8
    invoke-virtual {v0}, LL/C;->b()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    return v0
.end method

.method public final r(Lv/b0;Lo/O;Landroid/util/Pair;)Lv/b0;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    invoke-virtual {v1}, Lo/O;->p()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x1

    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move v3, v4

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    move v3, v5

    .line 21
    :goto_1
    invoke-static {v3}, Lr/k;->c(Z)V

    .line 22
    .line 23
    .line 24
    move-object/from16 v3, p1

    .line 25
    .line 26
    iget-object v6, v3, Lv/b0;->a:Lo/O;

    .line 27
    .line 28
    invoke-virtual/range {p0 .. p1}, Lv/D;->f(Lv/b0;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v7

    .line 32
    invoke-virtual/range {p1 .. p2}, Lv/b0;->h(Lo/O;)Lv/b0;

    .line 33
    .line 34
    .line 35
    move-result-object v9

    .line 36
    invoke-virtual {v1}, Lo/O;->p()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_2

    .line 41
    .line 42
    sget-object v10, Lv/b0;->u:LL/C;

    .line 43
    .line 44
    iget-wide v1, v0, Lv/D;->d0:J

    .line 45
    .line 46
    invoke-static {v1, v2}, Lr/w;->J(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v11

    .line 50
    sget-object v19, LL/k0;->d:LL/k0;

    .line 51
    .line 52
    iget-object v1, v0, Lv/D;->b:LO/x;

    .line 53
    .line 54
    sget-object v21, LS0/Z;->n:LS0/Z;

    .line 55
    .line 56
    const-wide/16 v17, 0x0

    .line 57
    .line 58
    move-wide v13, v11

    .line 59
    move-wide v15, v11

    .line 60
    move-object/from16 v20, v1

    .line 61
    .line 62
    invoke-virtual/range {v9 .. v21}, Lv/b0;->c(LL/C;JJJJLL/k0;LO/x;Ljava/util/List;)Lv/b0;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1, v10}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iget-wide v2, v1, Lv/b0;->s:J

    .line 71
    .line 72
    iput-wide v2, v1, Lv/b0;->q:J

    .line 73
    .line 74
    return-object v1

    .line 75
    :cond_2
    iget-object v3, v9, Lv/b0;->b:LL/C;

    .line 76
    .line 77
    iget-object v3, v3, LL/C;->a:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object v10, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    if-nez v10, :cond_3

    .line 86
    .line 87
    new-instance v11, LL/C;

    .line 88
    .line 89
    iget-object v12, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-direct {v11, v12}, LL/C;-><init>(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    iget-object v11, v9, Lv/b0;->b:LL/C;

    .line 96
    .line 97
    :goto_2
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v2, Ljava/lang/Long;

    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v12

    .line 105
    invoke-static {v7, v8}, Lr/w;->J(J)J

    .line 106
    .line 107
    .line 108
    move-result-wide v7

    .line 109
    invoke-virtual {v6}, Lo/O;->p()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_4

    .line 114
    .line 115
    iget-object v2, v0, Lv/D;->n:Lo/M;

    .line 116
    .line 117
    invoke-virtual {v6, v3, v2}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    iget-wide v2, v2, Lo/M;->e:J

    .line 122
    .line 123
    sub-long/2addr v7, v2

    .line 124
    :cond_4
    if-eqz v10, :cond_5

    .line 125
    .line 126
    cmp-long v2, v12, v7

    .line 127
    .line 128
    if-gez v2, :cond_6

    .line 129
    .line 130
    :cond_5
    move v1, v10

    .line 131
    move-object v10, v11

    .line 132
    move-wide v11, v12

    .line 133
    goto/16 :goto_6

    .line 134
    .line 135
    :cond_6
    if-nez v2, :cond_a

    .line 136
    .line 137
    iget-object v2, v9, Lv/b0;->k:LL/C;

    .line 138
    .line 139
    iget-object v2, v2, LL/C;->a:Ljava/lang/Object;

    .line 140
    .line 141
    invoke-virtual {v1, v2}, Lo/O;->b(Ljava/lang/Object;)I

    .line 142
    .line 143
    .line 144
    move-result v2

    .line 145
    const/4 v3, -0x1

    .line 146
    if-eq v2, v3, :cond_8

    .line 147
    .line 148
    iget-object v3, v0, Lv/D;->n:Lo/M;

    .line 149
    .line 150
    invoke-virtual {v1, v2, v3, v4}, Lo/O;->f(ILo/M;Z)Lo/M;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    iget v2, v2, Lo/M;->c:I

    .line 155
    .line 156
    iget-object v3, v11, LL/C;->a:Ljava/lang/Object;

    .line 157
    .line 158
    iget-object v4, v0, Lv/D;->n:Lo/M;

    .line 159
    .line 160
    invoke-virtual {v1, v3, v4}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    iget v3, v3, Lo/M;->c:I

    .line 165
    .line 166
    if-eq v2, v3, :cond_7

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_7
    return-object v9

    .line 170
    :cond_8
    :goto_3
    iget-object v2, v11, LL/C;->a:Ljava/lang/Object;

    .line 171
    .line 172
    iget-object v3, v0, Lv/D;->n:Lo/M;

    .line 173
    .line 174
    invoke-virtual {v1, v2, v3}, Lo/O;->g(Ljava/lang/Object;Lo/M;)Lo/M;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v11}, LL/C;->b()Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_9

    .line 182
    .line 183
    iget-object v1, v0, Lv/D;->n:Lo/M;

    .line 184
    .line 185
    iget v2, v11, LL/C;->b:I

    .line 186
    .line 187
    iget v3, v11, LL/C;->c:I

    .line 188
    .line 189
    invoke-virtual {v1, v2, v3}, Lo/M;->a(II)J

    .line 190
    .line 191
    .line 192
    move-result-wide v1

    .line 193
    :goto_4
    move-object v10, v11

    .line 194
    goto :goto_5

    .line 195
    :cond_9
    iget-object v1, v0, Lv/D;->n:Lo/M;

    .line 196
    .line 197
    iget-wide v1, v1, Lo/M;->d:J

    .line 198
    .line 199
    goto :goto_4

    .line 200
    :goto_5
    iget-wide v11, v9, Lv/b0;->s:J

    .line 201
    .line 202
    iget-wide v13, v9, Lv/b0;->s:J

    .line 203
    .line 204
    iget-wide v3, v9, Lv/b0;->d:J

    .line 205
    .line 206
    iget-wide v5, v9, Lv/b0;->s:J

    .line 207
    .line 208
    sub-long v17, v1, v5

    .line 209
    .line 210
    iget-object v5, v9, Lv/b0;->h:LL/k0;

    .line 211
    .line 212
    iget-object v6, v9, Lv/b0;->i:LO/x;

    .line 213
    .line 214
    iget-object v7, v9, Lv/b0;->j:Ljava/util/List;

    .line 215
    .line 216
    move-wide v15, v3

    .line 217
    move-object/from16 v19, v5

    .line 218
    .line 219
    move-object/from16 v20, v6

    .line 220
    .line 221
    move-object/from16 v21, v7

    .line 222
    .line 223
    invoke-virtual/range {v9 .. v21}, Lv/b0;->c(LL/C;JJJJLL/k0;LO/x;Ljava/util/List;)Lv/b0;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v3, v10}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    iput-wide v1, v3, Lv/b0;->q:J

    .line 232
    .line 233
    return-object v3

    .line 234
    :cond_a
    move-object v10, v11

    .line 235
    invoke-virtual {v10}, LL/C;->b()Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    xor-int/2addr v1, v5

    .line 240
    invoke-static {v1}, Lr/k;->g(Z)V

    .line 241
    .line 242
    .line 243
    iget-wide v1, v9, Lv/b0;->r:J

    .line 244
    .line 245
    sub-long v3, v12, v7

    .line 246
    .line 247
    sub-long/2addr v1, v3

    .line 248
    const-wide/16 v3, 0x0

    .line 249
    .line 250
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 251
    .line 252
    .line 253
    move-result-wide v17

    .line 254
    iget-wide v1, v9, Lv/b0;->q:J

    .line 255
    .line 256
    iget-object v3, v9, Lv/b0;->k:LL/C;

    .line 257
    .line 258
    iget-object v4, v9, Lv/b0;->b:LL/C;

    .line 259
    .line 260
    invoke-virtual {v3, v4}, LL/C;->equals(Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-eqz v3, :cond_b

    .line 265
    .line 266
    add-long v1, v12, v17

    .line 267
    .line 268
    :cond_b
    iget-object v3, v9, Lv/b0;->h:LL/k0;

    .line 269
    .line 270
    iget-object v4, v9, Lv/b0;->i:LO/x;

    .line 271
    .line 272
    iget-object v5, v9, Lv/b0;->j:Ljava/util/List;

    .line 273
    .line 274
    move-wide v11, v12

    .line 275
    move-wide v13, v11

    .line 276
    move-wide v15, v11

    .line 277
    move-object/from16 v19, v3

    .line 278
    .line 279
    move-object/from16 v20, v4

    .line 280
    .line 281
    move-object/from16 v21, v5

    .line 282
    .line 283
    invoke-virtual/range {v9 .. v21}, Lv/b0;->c(LL/C;JJJJLL/k0;LO/x;Ljava/util/List;)Lv/b0;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    iput-wide v1, v3, Lv/b0;->q:J

    .line 288
    .line 289
    return-object v3

    .line 290
    :goto_6
    invoke-virtual {v10}, LL/C;->b()Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    xor-int/2addr v2, v5

    .line 295
    invoke-static {v2}, Lr/k;->g(Z)V

    .line 296
    .line 297
    .line 298
    if-nez v1, :cond_c

    .line 299
    .line 300
    sget-object v2, LL/k0;->d:LL/k0;

    .line 301
    .line 302
    :goto_7
    move-object/from16 v19, v2

    .line 303
    .line 304
    goto :goto_8

    .line 305
    :cond_c
    iget-object v2, v9, Lv/b0;->h:LL/k0;

    .line 306
    .line 307
    goto :goto_7

    .line 308
    :goto_8
    if-nez v1, :cond_d

    .line 309
    .line 310
    iget-object v2, v0, Lv/D;->b:LO/x;

    .line 311
    .line 312
    :goto_9
    move-object/from16 v20, v2

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :cond_d
    iget-object v2, v9, Lv/b0;->i:LO/x;

    .line 316
    .line 317
    goto :goto_9

    .line 318
    :goto_a
    if-nez v1, :cond_e

    .line 319
    .line 320
    sget-object v1, LS0/I;->k:LS0/G;

    .line 321
    .line 322
    sget-object v1, LS0/Z;->n:LS0/Z;

    .line 323
    .line 324
    :goto_b
    move-object/from16 v21, v1

    .line 325
    .line 326
    goto :goto_c

    .line 327
    :cond_e
    iget-object v1, v9, Lv/b0;->j:Ljava/util/List;

    .line 328
    .line 329
    goto :goto_b

    .line 330
    :goto_c
    const-wide/16 v17, 0x0

    .line 331
    .line 332
    move-wide v13, v11

    .line 333
    move-wide v15, v11

    .line 334
    invoke-virtual/range {v9 .. v21}, Lv/b0;->c(LL/C;JJJJLL/k0;LO/x;Ljava/util/List;)Lv/b0;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-virtual {v1, v10}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    iput-wide v11, v1, Lv/b0;->q:J

    .line 343
    .line 344
    return-object v1
.end method

.method public final s(Lo/O;IJ)Landroid/util/Pair;
    .locals 6

    .line 1
    invoke-virtual {p1}, Lo/O;->p()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput p2, p0, Lv/D;->c0:I

    .line 10
    .line 11
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    cmp-long p1, p3, p1

    .line 17
    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    move-wide p3, v1

    .line 21
    :cond_0
    iput-wide p3, p0, Lv/D;->d0:J

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    return-object p1

    .line 25
    :cond_1
    const/4 v0, -0x1

    .line 26
    if-eq p2, v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1}, Lo/O;->o()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-lt p2, v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    move v3, p2

    .line 36
    goto :goto_2

    .line 37
    :cond_3
    :goto_1
    const/4 p2, 0x0

    .line 38
    invoke-virtual {p1, p2}, Lo/O;->a(Z)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    iget-object p3, p0, LZ/d;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p3, Lo/N;

    .line 45
    .line 46
    invoke-virtual {p1, p2, p3, v1, v2}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    iget-wide p3, p3, Lo/N;->l:J

    .line 51
    .line 52
    invoke-static {p3, p4}, Lr/w;->V(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide p3

    .line 56
    goto :goto_0

    .line 57
    :goto_2
    iget-object p2, p0, LZ/d;->a:Ljava/lang/Object;

    .line 58
    .line 59
    move-object v1, p2

    .line 60
    check-cast v1, Lo/N;

    .line 61
    .line 62
    iget-object v2, p0, Lv/D;->n:Lo/M;

    .line 63
    .line 64
    invoke-static {p3, p4}, Lr/w;->J(J)J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    move-object v0, p1

    .line 69
    invoke-virtual/range {v0 .. v5}, Lo/O;->i(Lo/N;Lo/M;IJ)Landroid/util/Pair;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method

.method public final t(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv/D;->R:Lr/p;

    .line 2
    .line 3
    iget v1, v0, Lr/p;->a:I

    .line 4
    .line 5
    if-ne p1, v1, :cond_1

    .line 6
    .line 7
    iget v0, v0, Lr/p;->b:I

    .line 8
    .line 9
    if-eq p2, v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    :goto_0
    new-instance v0, Lr/p;

    .line 14
    .line 15
    invoke-direct {v0, p1, p2}, Lr/p;-><init>(II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lv/D;->R:Lr/p;

    .line 19
    .line 20
    new-instance v0, Lv/s;

    .line 21
    .line 22
    invoke-direct {v0, p1, p2}, Lv/s;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lv/D;->l:Lr/j;

    .line 26
    .line 27
    const/16 v2, 0x18

    .line 28
    .line 29
    invoke-virtual {v1, v2, v0}, Lr/j;->e(ILr/g;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lr/p;

    .line 33
    .line 34
    invoke-direct {v0, p1, p2}, Lr/p;-><init>(II)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    const/16 p2, 0xe

    .line 39
    .line 40
    invoke-virtual {p0, p1, p2, v0}, Lv/D;->w(IILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final u()V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->o()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    iget-object v1, p0, Lv/D;->y:Lv/e;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-virtual {v1, v2, v0}, Lv/e;->d(IZ)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v3, -0x1

    .line 16
    const/4 v4, 0x1

    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    move v3, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v3, v4

    .line 22
    :goto_0
    invoke-virtual {p0, v1, v3, v0}, Lv/D;->A(IIZ)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lv/D;->b0:Lv/b0;

    .line 26
    .line 27
    iget v1, v0, Lv/b0;->e:I

    .line 28
    .line 29
    if-eq v1, v4, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Lv/b0;->e(Lv/m;)Lv/b0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, v0, Lv/b0;->a:Lo/O;

    .line 38
    .line 39
    invoke-virtual {v1}, Lo/O;->p()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    :cond_2
    invoke-virtual {v0, v2}, Lv/b0;->g(I)Lv/b0;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    iget v0, p0, Lv/D;->D:I

    .line 51
    .line 52
    add-int/2addr v0, v4

    .line 53
    iput v0, p0, Lv/D;->D:I

    .line 54
    .line 55
    iget-object v0, p0, Lv/D;->k:Lv/J;

    .line 56
    .line 57
    iget-object v0, v0, Lv/J;->r:Lr/s;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lr/s;->b()Lr/r;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-object v0, v0, Lr/s;->a:Landroid/os/Handler;

    .line 67
    .line 68
    const/16 v2, 0x1d

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, v1, Lr/r;->a:Landroid/os/Message;

    .line 75
    .line 76
    invoke-virtual {v1}, Lr/r;->b()V

    .line 77
    .line 78
    .line 79
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    const/4 v12, -0x1

    .line 85
    const/4 v7, 0x1

    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v9, 0x5

    .line 88
    move-object v5, p0

    .line 89
    invoke-virtual/range {v5 .. v12}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final v()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv/D;->O:Landroid/view/SurfaceHolder;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lv/D;->v:Lv/A;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Landroid/view/SurfaceHolder;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lv/D;->O:Landroid/view/SurfaceHolder;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final w(IILjava/lang/Object;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lv/D;->g:[Lv/f;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_3

    .line 7
    .line 8
    aget-object v6, v0, v3

    .line 9
    .line 10
    const/4 v4, -0x1

    .line 11
    if-eq p1, v4, :cond_0

    .line 12
    .line 13
    iget v5, v6, Lv/f;->k:I

    .line 14
    .line 15
    if-ne v5, p1, :cond_2

    .line 16
    .line 17
    :cond_0
    iget-object v5, p0, Lv/D;->b0:Lv/b0;

    .line 18
    .line 19
    invoke-virtual {p0, v5}, Lv/D;->m(Lv/b0;)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    move v7, v4

    .line 24
    new-instance v4, Lv/e0;

    .line 25
    .line 26
    iget-object v8, p0, Lv/D;->b0:Lv/b0;

    .line 27
    .line 28
    iget-object v8, v8, Lv/b0;->a:Lo/O;

    .line 29
    .line 30
    if-ne v5, v7, :cond_1

    .line 31
    .line 32
    move v5, v2

    .line 33
    :cond_1
    iget-object v9, p0, Lv/D;->u:Lr/q;

    .line 34
    .line 35
    move-object v7, v8

    .line 36
    move v8, v5

    .line 37
    iget-object v5, p0, Lv/D;->k:Lv/J;

    .line 38
    .line 39
    iget-object v10, v5, Lv/J;->t:Landroid/os/Looper;

    .line 40
    .line 41
    invoke-direct/range {v4 .. v10}, Lv/e0;-><init>(Lv/c0;Lv/d0;Lo/O;ILr/q;Landroid/os/Looper;)V

    .line 42
    .line 43
    .line 44
    iget-boolean v5, v4, Lv/e0;->g:Z

    .line 45
    .line 46
    xor-int/lit8 v5, v5, 0x1

    .line 47
    .line 48
    invoke-static {v5}, Lr/k;->g(Z)V

    .line 49
    .line 50
    .line 51
    iput p2, v4, Lv/e0;->d:I

    .line 52
    .line 53
    iget-boolean v5, v4, Lv/e0;->g:Z

    .line 54
    .line 55
    xor-int/lit8 v5, v5, 0x1

    .line 56
    .line 57
    invoke-static {v5}, Lr/k;->g(Z)V

    .line 58
    .line 59
    .line 60
    iput-object p3, v4, Lv/e0;->e:Ljava/lang/Object;

    .line 61
    .line 62
    invoke-virtual {v4}, Lv/e0;->c()V

    .line 63
    .line 64
    .line 65
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    return-void
.end method

.method public final x(Landroid/view/Surface;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v3, v0, Lv/D;->g:[Lv/f;

    .line 11
    .line 12
    array-length v4, v3

    .line 13
    const/4 v5, 0x0

    .line 14
    move v6, v5

    .line 15
    :goto_0
    const/4 v7, 0x2

    .line 16
    const/4 v8, 0x1

    .line 17
    if-ge v6, v4, :cond_2

    .line 18
    .line 19
    aget-object v11, v3, v6

    .line 20
    .line 21
    iget v9, v11, Lv/f;->k:I

    .line 22
    .line 23
    if-ne v9, v7, :cond_1

    .line 24
    .line 25
    iget-object v7, v0, Lv/D;->b0:Lv/b0;

    .line 26
    .line 27
    invoke-virtual {v0, v7}, Lv/D;->m(Lv/b0;)I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    new-instance v9, Lv/e0;

    .line 32
    .line 33
    iget-object v10, v0, Lv/D;->k:Lv/J;

    .line 34
    .line 35
    iget-object v12, v0, Lv/D;->b0:Lv/b0;

    .line 36
    .line 37
    iget-object v12, v12, Lv/b0;->a:Lo/O;

    .line 38
    .line 39
    const/4 v13, -0x1

    .line 40
    if-ne v7, v13, :cond_0

    .line 41
    .line 42
    move v13, v5

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move v13, v7

    .line 45
    :goto_1
    iget-object v14, v0, Lv/D;->u:Lr/q;

    .line 46
    .line 47
    iget-object v15, v10, Lv/J;->t:Landroid/os/Looper;

    .line 48
    .line 49
    invoke-direct/range {v9 .. v15}, Lv/e0;-><init>(Lv/c0;Lv/d0;Lo/O;ILr/q;Landroid/os/Looper;)V

    .line 50
    .line 51
    .line 52
    iget-boolean v7, v9, Lv/e0;->g:Z

    .line 53
    .line 54
    xor-int/2addr v7, v8

    .line 55
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 56
    .line 57
    .line 58
    iput v8, v9, Lv/e0;->d:I

    .line 59
    .line 60
    iget-boolean v7, v9, Lv/e0;->g:Z

    .line 61
    .line 62
    xor-int/2addr v7, v8

    .line 63
    invoke-static {v7}, Lr/k;->g(Z)V

    .line 64
    .line 65
    .line 66
    iput-object v1, v9, Lv/e0;->e:Ljava/lang/Object;

    .line 67
    .line 68
    invoke-virtual {v9}, Lv/e0;->c()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    iget-object v3, v0, Lv/D;->M:Ljava/lang/Object;

    .line 78
    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    if-eq v3, v1, :cond_4

    .line 82
    .line 83
    :try_start_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    move v4, v5

    .line 88
    :goto_2
    if-ge v4, v3, :cond_3

    .line 89
    .line 90
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    add-int/lit8 v4, v4, 0x1

    .line 95
    .line 96
    check-cast v6, Lv/e0;

    .line 97
    .line 98
    iget-wide v9, v0, Lv/D;->B:J

    .line 99
    .line 100
    invoke-virtual {v6, v9, v10}, Lv/e0;->a(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    .line 102
    .line 103
    goto :goto_2

    .line 104
    :catch_0
    move v5, v8

    .line 105
    goto :goto_3

    .line 106
    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 111
    .line 112
    .line 113
    :cond_3
    :goto_3
    iget-object v2, v0, Lv/D;->M:Ljava/lang/Object;

    .line 114
    .line 115
    iget-object v3, v0, Lv/D;->N:Landroid/view/Surface;

    .line 116
    .line 117
    if-ne v2, v3, :cond_4

    .line 118
    .line 119
    invoke-virtual {v3}, Landroid/view/Surface;->release()V

    .line 120
    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    iput-object v2, v0, Lv/D;->N:Landroid/view/Surface;

    .line 124
    .line 125
    :cond_4
    iput-object v1, v0, Lv/D;->M:Ljava/lang/Object;

    .line 126
    .line 127
    if-eqz v5, :cond_5

    .line 128
    .line 129
    new-instance v1, LD0/c;

    .line 130
    .line 131
    const-string v2, "Detaching surface timed out."

    .line 132
    .line 133
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    new-instance v2, Lv/m;

    .line 137
    .line 138
    const/16 v3, 0x3eb

    .line 139
    .line 140
    invoke-direct {v2, v7, v1, v3}, Lv/m;-><init>(ILjava/lang/Exception;I)V

    .line 141
    .line 142
    .line 143
    iget-object v1, v0, Lv/D;->b0:Lv/b0;

    .line 144
    .line 145
    iget-object v3, v1, Lv/b0;->b:LL/C;

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Lv/b0;->b(LL/C;)Lv/b0;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    iget-wide v3, v1, Lv/b0;->s:J

    .line 152
    .line 153
    iput-wide v3, v1, Lv/b0;->q:J

    .line 154
    .line 155
    const-wide/16 v3, 0x0

    .line 156
    .line 157
    iput-wide v3, v1, Lv/b0;->r:J

    .line 158
    .line 159
    invoke-virtual {v1, v8}, Lv/b0;->g(I)Lv/b0;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v1, v2}, Lv/b0;->e(Lv/m;)Lv/b0;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    iget v2, v0, Lv/D;->D:I

    .line 168
    .line 169
    add-int/2addr v2, v8

    .line 170
    iput v2, v0, Lv/D;->D:I

    .line 171
    .line 172
    iget-object v2, v0, Lv/D;->k:Lv/J;

    .line 173
    .line 174
    iget-object v2, v2, Lv/J;->r:Lr/s;

    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {}, Lr/s;->b()Lr/r;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    iget-object v2, v2, Lr/s;->a:Landroid/os/Handler;

    .line 184
    .line 185
    const/4 v4, 0x6

    .line 186
    invoke-virtual {v2, v4}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    iput-object v2, v3, Lr/r;->a:Landroid/os/Message;

    .line 191
    .line 192
    invoke-virtual {v3}, Lr/r;->b()V

    .line 193
    .line 194
    .line 195
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    const/4 v7, -0x1

    .line 201
    const/4 v2, 0x0

    .line 202
    const/4 v3, 0x0

    .line 203
    const/4 v4, 0x5

    .line 204
    invoke-virtual/range {v0 .. v7}, Lv/D;->B(Lv/b0;IZIJI)V

    .line 205
    .line 206
    .line 207
    :cond_5
    return-void
.end method

.method public final y(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lv/D;->D()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv/D;->v()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lv/D;->x(Landroid/view/Surface;)V

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, -0x1

    .line 15
    :goto_0
    invoke-virtual {p0, p1, p1}, Lv/D;->t(II)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final z()V
    .locals 15

    .line 1
    iget-object v0, p0, Lv/D;->J:Lo/G;

    .line 2
    .line 3
    sget v1, Lr/w;->a:I

    .line 4
    .line 5
    iget-object v1, p0, Lv/D;->f:Lv/D;

    .line 6
    .line 7
    invoke-virtual {v1}, Lv/D;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-object v3, v1, LZ/d;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v3, Lo/N;

    .line 14
    .line 15
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {v4}, Lo/O;->p()Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const-wide/16 v6, 0x0

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const/4 v9, 0x1

    .line 27
    if-nez v5, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Lv/D;->i()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    invoke-virtual {v4, v5, v3, v6, v7}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget-boolean v4, v4, Lo/N;->h:Z

    .line 38
    .line 39
    if-eqz v4, :cond_0

    .line 40
    .line 41
    move v4, v9

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v4, v8

    .line 44
    :goto_0
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v5}, Lo/O;->p()Z

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    const/4 v11, -0x1

    .line 53
    if-eqz v10, :cond_1

    .line 54
    .line 55
    move v5, v11

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    invoke-virtual {v1}, Lv/D;->i()I

    .line 58
    .line 59
    .line 60
    move-result v10

    .line 61
    invoke-virtual {v1}, Lv/D;->D()V

    .line 62
    .line 63
    .line 64
    iget v12, v1, Lv/D;->C:I

    .line 65
    .line 66
    if-ne v12, v9, :cond_2

    .line 67
    .line 68
    move v12, v8

    .line 69
    :cond_2
    invoke-virtual {v1}, Lv/D;->D()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v10, v12}, Lo/O;->k(II)I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    :goto_1
    if-eq v5, v11, :cond_3

    .line 77
    .line 78
    move v5, v9

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v5, v8

    .line 81
    :goto_2
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    invoke-virtual {v10}, Lo/O;->p()Z

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    if-eqz v12, :cond_4

    .line 90
    .line 91
    move v10, v11

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    invoke-virtual {v1}, Lv/D;->i()I

    .line 94
    .line 95
    .line 96
    move-result v12

    .line 97
    invoke-virtual {v1}, Lv/D;->D()V

    .line 98
    .line 99
    .line 100
    iget v13, v1, Lv/D;->C:I

    .line 101
    .line 102
    if-ne v13, v9, :cond_5

    .line 103
    .line 104
    move v13, v8

    .line 105
    :cond_5
    invoke-virtual {v1}, Lv/D;->D()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v10, v12, v13, v8}, Lo/O;->e(IIZ)I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    :goto_3
    if-eq v10, v11, :cond_6

    .line 113
    .line 114
    move v10, v9

    .line 115
    goto :goto_4

    .line 116
    :cond_6
    move v10, v8

    .line 117
    :goto_4
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    invoke-virtual {v11}, Lo/O;->p()Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-nez v12, :cond_7

    .line 126
    .line 127
    invoke-virtual {v1}, Lv/D;->i()I

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    invoke-virtual {v11, v12, v3, v6, v7}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    invoke-virtual {v11}, Lo/N;->a()Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_7

    .line 140
    .line 141
    move v11, v9

    .line 142
    goto :goto_5

    .line 143
    :cond_7
    move v11, v8

    .line 144
    :goto_5
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 145
    .line 146
    .line 147
    move-result-object v12

    .line 148
    invoke-virtual {v12}, Lo/O;->p()Z

    .line 149
    .line 150
    .line 151
    move-result v13

    .line 152
    if-nez v13, :cond_8

    .line 153
    .line 154
    invoke-virtual {v1}, Lv/D;->i()I

    .line 155
    .line 156
    .line 157
    move-result v13

    .line 158
    invoke-virtual {v12, v13, v3, v6, v7}, Lo/O;->m(ILo/N;J)Lo/N;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    iget-boolean v3, v3, Lo/N;->i:Z

    .line 163
    .line 164
    if-eqz v3, :cond_8

    .line 165
    .line 166
    move v3, v9

    .line 167
    goto :goto_6

    .line 168
    :cond_8
    move v3, v8

    .line 169
    :goto_6
    invoke-virtual {v1}, Lv/D;->l()Lo/O;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v1}, Lo/O;->p()Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    new-instance v6, Le1/b;

    .line 178
    .line 179
    invoke-direct {v6}, Le1/b;-><init>()V

    .line 180
    .line 181
    .line 182
    iget-object v7, v6, Le1/b;->k:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v7, LM/d;

    .line 185
    .line 186
    iget-object v12, p0, Lv/D;->c:Lo/G;

    .line 187
    .line 188
    iget-object v12, v12, Lo/G;->a:Lo/l;

    .line 189
    .line 190
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 191
    .line 192
    .line 193
    move v13, v8

    .line 194
    :goto_7
    iget-object v14, v12, Lo/l;->a:Landroid/util/SparseBooleanArray;

    .line 195
    .line 196
    invoke-virtual {v14}, Landroid/util/SparseBooleanArray;->size()I

    .line 197
    .line 198
    .line 199
    move-result v14

    .line 200
    if-ge v13, v14, :cond_9

    .line 201
    .line 202
    invoke-virtual {v12, v13}, Lo/l;->a(I)I

    .line 203
    .line 204
    .line 205
    move-result v14

    .line 206
    invoke-virtual {v7, v14}, LM/d;->a(I)V

    .line 207
    .line 208
    .line 209
    add-int/lit8 v13, v13, 0x1

    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_9
    xor-int/lit8 v12, v2, 0x1

    .line 213
    .line 214
    const/4 v13, 0x4

    .line 215
    invoke-virtual {v6, v13, v12}, Le1/b;->h(IZ)V

    .line 216
    .line 217
    .line 218
    if-eqz v4, :cond_a

    .line 219
    .line 220
    if-nez v2, :cond_a

    .line 221
    .line 222
    move v13, v9

    .line 223
    goto :goto_8

    .line 224
    :cond_a
    move v13, v8

    .line 225
    :goto_8
    const/4 v14, 0x5

    .line 226
    invoke-virtual {v6, v14, v13}, Le1/b;->h(IZ)V

    .line 227
    .line 228
    .line 229
    if-eqz v5, :cond_b

    .line 230
    .line 231
    if-nez v2, :cond_b

    .line 232
    .line 233
    move v13, v9

    .line 234
    goto :goto_9

    .line 235
    :cond_b
    move v13, v8

    .line 236
    :goto_9
    const/4 v14, 0x6

    .line 237
    invoke-virtual {v6, v14, v13}, Le1/b;->h(IZ)V

    .line 238
    .line 239
    .line 240
    if-nez v1, :cond_d

    .line 241
    .line 242
    if-nez v5, :cond_c

    .line 243
    .line 244
    if-eqz v11, :cond_c

    .line 245
    .line 246
    if-eqz v4, :cond_d

    .line 247
    .line 248
    :cond_c
    if-nez v2, :cond_d

    .line 249
    .line 250
    move v5, v9

    .line 251
    goto :goto_a

    .line 252
    :cond_d
    move v5, v8

    .line 253
    :goto_a
    const/4 v13, 0x7

    .line 254
    invoke-virtual {v6, v13, v5}, Le1/b;->h(IZ)V

    .line 255
    .line 256
    .line 257
    if-eqz v10, :cond_e

    .line 258
    .line 259
    if-nez v2, :cond_e

    .line 260
    .line 261
    move v5, v9

    .line 262
    goto :goto_b

    .line 263
    :cond_e
    move v5, v8

    .line 264
    :goto_b
    const/16 v13, 0x8

    .line 265
    .line 266
    invoke-virtual {v6, v13, v5}, Le1/b;->h(IZ)V

    .line 267
    .line 268
    .line 269
    if-nez v1, :cond_10

    .line 270
    .line 271
    if-nez v10, :cond_f

    .line 272
    .line 273
    if-eqz v11, :cond_10

    .line 274
    .line 275
    if-eqz v3, :cond_10

    .line 276
    .line 277
    :cond_f
    if-nez v2, :cond_10

    .line 278
    .line 279
    move v1, v9

    .line 280
    goto :goto_c

    .line 281
    :cond_10
    move v1, v8

    .line 282
    :goto_c
    const/16 v3, 0x9

    .line 283
    .line 284
    invoke-virtual {v6, v3, v1}, Le1/b;->h(IZ)V

    .line 285
    .line 286
    .line 287
    const/16 v1, 0xa

    .line 288
    .line 289
    invoke-virtual {v6, v1, v12}, Le1/b;->h(IZ)V

    .line 290
    .line 291
    .line 292
    if-eqz v4, :cond_11

    .line 293
    .line 294
    if-nez v2, :cond_11

    .line 295
    .line 296
    move v1, v9

    .line 297
    goto :goto_d

    .line 298
    :cond_11
    move v1, v8

    .line 299
    :goto_d
    const/16 v3, 0xb

    .line 300
    .line 301
    invoke-virtual {v6, v3, v1}, Le1/b;->h(IZ)V

    .line 302
    .line 303
    .line 304
    if-eqz v4, :cond_12

    .line 305
    .line 306
    if-nez v2, :cond_12

    .line 307
    .line 308
    move v8, v9

    .line 309
    :cond_12
    const/16 v1, 0xc

    .line 310
    .line 311
    invoke-virtual {v6, v1, v8}, Le1/b;->h(IZ)V

    .line 312
    .line 313
    .line 314
    new-instance v1, Lo/G;

    .line 315
    .line 316
    invoke-virtual {v7}, LM/d;->b()Lo/l;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-direct {v1, v2}, Lo/G;-><init>(Lo/l;)V

    .line 321
    .line 322
    .line 323
    iput-object v1, p0, Lv/D;->J:Lo/G;

    .line 324
    .line 325
    invoke-virtual {v1, v0}, Lo/G;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-nez v0, :cond_13

    .line 330
    .line 331
    new-instance v0, Lv/u;

    .line 332
    .line 333
    invoke-direct {v0, p0}, Lv/u;-><init>(Lv/D;)V

    .line 334
    .line 335
    .line 336
    iget-object v1, p0, Lv/D;->l:Lr/j;

    .line 337
    .line 338
    const/16 v2, 0xd

    .line 339
    .line 340
    invoke-virtual {v1, v2, v0}, Lr/j;->c(ILr/g;)V

    .line 341
    .line 342
    .line 343
    :cond_13
    return-void
.end method
