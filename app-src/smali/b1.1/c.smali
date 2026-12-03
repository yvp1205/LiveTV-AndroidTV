.class public final Lb1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt1/b;


# static fields
.field public static y:J = 0x1L

.field public static final z:Ljava/util/HashMap;


# instance fields
.field public final a:Lio/flutter/embedding/engine/FlutterJNI;

.field public final b:Lio/flutter/embedding/engine/renderer/j;

.field public final c:Lc1/b;

.field public final d:LC0/b;

.field public final e:Lm1/a;

.field public final f:LC/p;

.field public final g:LH/m;

.field public final h:Le1/b;

.field public final i:Lk1/a;

.field public final j:Lk1/a;

.field public final k:Lk1/l;

.field public final l:LC/d;

.field public final m:Le1/b;

.field public final n:Le1/b;

.field public final o:Lk1/n;

.field public final p:Le1/b;

.field public final q:Lk1/b;

.field public final r:LC/d;

.field public final s:Lio/flutter/plugin/platform/r;

.field public final t:Lio/flutter/plugin/platform/q;

.field public final u:LC/d;

.field public final v:Ljava/util/HashSet;

.field public final w:J

.field public final x:Lb1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lb1/c;->z:Ljava/util/HashMap;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/flutter/embedding/engine/FlutterJNI;Lio/flutter/plugin/platform/r;ZZ)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lb1/c;->v:Ljava/util/HashSet;

    .line 10
    .line 11
    new-instance v0, Lb1/a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lb1/a;-><init>(Lb1/c;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lb1/c;->x:Lb1/a;

    .line 17
    .line 18
    sget-wide v0, Lb1/c;->y:J

    .line 19
    .line 20
    const-wide/16 v2, 0x1

    .line 21
    .line 22
    add-long/2addr v2, v0

    .line 23
    sput-wide v2, Lb1/c;->y:J

    .line 24
    .line 25
    iput-wide v0, p0, Lb1/c;->w:J

    .line 26
    .line 27
    sget-object v2, Lb1/c;->z:Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v2, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->createPackageContext(Ljava/lang/String;I)Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 49
    goto :goto_0

    .line 50
    :catch_0
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    invoke-static {}, LC/d;->X()LC/d;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-nez p2, :cond_0

    .line 59
    .line 60
    iget-object p2, v1, LC/d;->l:Ljava/lang/Object;

    .line 61
    .line 62
    new-instance p2, Lio/flutter/embedding/engine/FlutterJNI;

    .line 63
    .line 64
    invoke-direct {p2}, Lio/flutter/embedding/engine/FlutterJNI;-><init>()V

    .line 65
    .line 66
    .line 67
    :cond_0
    iput-object p2, p0, Lb1/c;->a:Lio/flutter/embedding/engine/FlutterJNI;

    .line 68
    .line 69
    new-instance v2, Lc1/b;

    .line 70
    .line 71
    iget-wide v3, p0, Lb1/c;->w:J

    .line 72
    .line 73
    invoke-direct {v2, p2, v0, v3, v4}, Lc1/b;-><init>(Lio/flutter/embedding/engine/FlutterJNI;Landroid/content/res/AssetManager;J)V

    .line 74
    .line 75
    .line 76
    iput-object v2, p0, Lb1/c;->c:Lc1/b;

    .line 77
    .line 78
    iget-object v0, v2, Lc1/b;->m:Lc1/g;

    .line 79
    .line 80
    invoke-virtual {p2, v0}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformMessageHandler(Lc1/h;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, LC/d;->X()LC/d;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v0, LC/p;

    .line 91
    .line 92
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 93
    .line 94
    .line 95
    new-instance v3, Le1/b;

    .line 96
    .line 97
    const/4 v4, 0x2

    .line 98
    invoke-direct {v3, v0, v4}, Le1/b;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    new-instance v4, LC/p;

    .line 102
    .line 103
    const-string v5, "flutter/accessibility"

    .line 104
    .line 105
    sget-object v6, Ll1/r;->a:Ll1/r;

    .line 106
    .line 107
    invoke-direct {v4, v2, v5, v6}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 108
    .line 109
    .line 110
    iput-object v4, v0, LC/p;->j:Ljava/lang/Object;

    .line 111
    .line 112
    invoke-virtual {v4, v3}, LC/p;->w(Ll1/b;)V

    .line 113
    .line 114
    .line 115
    iput-object p2, v0, LC/p;->k:Ljava/lang/Object;

    .line 116
    .line 117
    iput-object v0, p0, Lb1/c;->f:LC/p;

    .line 118
    .line 119
    new-instance v0, LB/k;

    .line 120
    .line 121
    invoke-direct {v0, v2}, LB/k;-><init>(Lc1/b;)V

    .line 122
    .line 123
    .line 124
    new-instance v0, LH/m;

    .line 125
    .line 126
    invoke-direct {v0, v2}, LH/m;-><init>(Lc1/b;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, Lb1/c;->g:LH/m;

    .line 130
    .line 131
    new-instance v0, LC/d;

    .line 132
    .line 133
    const/16 v3, 0x15

    .line 134
    .line 135
    invoke-direct {v0, v2, v3}, LC/d;-><init>(Lc1/b;I)V

    .line 136
    .line 137
    .line 138
    new-instance v3, Le1/b;

    .line 139
    .line 140
    const/4 v4, 0x6

    .line 141
    invoke-direct {v3, v2, v4}, Le1/b;-><init>(Lc1/b;I)V

    .line 142
    .line 143
    .line 144
    iput-object v3, p0, Lb1/c;->h:Le1/b;

    .line 145
    .line 146
    new-instance v3, Lk1/a;

    .line 147
    .line 148
    const/4 v4, 0x1

    .line 149
    invoke-direct {v3, v2, v4}, Lk1/a;-><init>(Lc1/b;I)V

    .line 150
    .line 151
    .line 152
    iput-object v3, p0, Lb1/c;->i:Lk1/a;

    .line 153
    .line 154
    new-instance v3, Lk1/a;

    .line 155
    .line 156
    const/4 v4, 0x0

    .line 157
    invoke-direct {v3, v2, v4}, Lk1/a;-><init>(Lc1/b;I)V

    .line 158
    .line 159
    .line 160
    iput-object v3, p0, Lb1/c;->j:Lk1/a;

    .line 161
    .line 162
    new-instance v3, LC/d;

    .line 163
    .line 164
    const/16 v4, 0x16

    .line 165
    .line 166
    invoke-direct {v3, v2, v4}, LC/d;-><init>(Lc1/b;I)V

    .line 167
    .line 168
    .line 169
    iput-object v3, p0, Lb1/c;->l:LC/d;

    .line 170
    .line 171
    new-instance v3, LC/d;

    .line 172
    .line 173
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-direct {v3, v2, v4}, LC/d;-><init>(Lc1/b;Landroid/content/pm/PackageManager;)V

    .line 178
    .line 179
    .line 180
    new-instance v4, Lk1/l;

    .line 181
    .line 182
    invoke-direct {v4, v2, p5}, Lk1/l;-><init>(Lc1/b;Z)V

    .line 183
    .line 184
    .line 185
    iput-object v4, p0, Lb1/c;->k:Lk1/l;

    .line 186
    .line 187
    new-instance p5, Le1/b;

    .line 188
    .line 189
    const/16 v4, 0xd

    .line 190
    .line 191
    invoke-direct {p5, v2, v4}, Le1/b;-><init>(Lc1/b;I)V

    .line 192
    .line 193
    .line 194
    iput-object p5, p0, Lb1/c;->m:Le1/b;

    .line 195
    .line 196
    new-instance p5, Le1/b;

    .line 197
    .line 198
    const/16 v4, 0xf

    .line 199
    .line 200
    invoke-direct {p5, v2, v4}, Le1/b;-><init>(Lc1/b;I)V

    .line 201
    .line 202
    .line 203
    iput-object p5, p0, Lb1/c;->n:Le1/b;

    .line 204
    .line 205
    new-instance p5, Lk1/n;

    .line 206
    .line 207
    invoke-direct {p5, v2}, Lk1/n;-><init>(Lc1/b;)V

    .line 208
    .line 209
    .line 210
    iput-object p5, p0, Lb1/c;->o:Lk1/n;

    .line 211
    .line 212
    new-instance v4, Le1/b;

    .line 213
    .line 214
    const/16 v5, 0x11

    .line 215
    .line 216
    invoke-direct {v4, v2, v5}, Le1/b;-><init>(Lc1/b;I)V

    .line 217
    .line 218
    .line 219
    iput-object v4, p0, Lb1/c;->p:Le1/b;

    .line 220
    .line 221
    new-instance v4, Lk1/b;

    .line 222
    .line 223
    invoke-direct {v4, v2}, Lk1/b;-><init>(Lc1/b;)V

    .line 224
    .line 225
    .line 226
    iput-object v4, p0, Lb1/c;->q:Lk1/b;

    .line 227
    .line 228
    new-instance v4, LC/d;

    .line 229
    .line 230
    const/16 v5, 0x1b

    .line 231
    .line 232
    invoke-direct {v4, v2, v5}, LC/d;-><init>(Lc1/b;I)V

    .line 233
    .line 234
    .line 235
    iput-object v4, p0, Lb1/c;->r:LC/d;

    .line 236
    .line 237
    new-instance v2, Lm1/a;

    .line 238
    .line 239
    invoke-direct {v2, p1, v0}, Lm1/a;-><init>(Landroid/content/Context;LC/d;)V

    .line 240
    .line 241
    .line 242
    iput-object v2, p0, Lb1/c;->e:Lm1/a;

    .line 243
    .line 244
    iget-object v0, v1, LC/d;->k:Ljava/lang/Object;

    .line 245
    .line 246
    check-cast v0, Lf1/c;

    .line 247
    .line 248
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    const/4 v5, 0x0

    .line 253
    if-nez v4, :cond_1

    .line 254
    .line 255
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-virtual {v0, v4}, Lf1/c;->d(Landroid/content/Context;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, p1, v5}, Lf1/c;->a(Landroid/content/Context;[Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    :cond_1
    new-instance v4, Lio/flutter/plugin/platform/q;

    .line 266
    .line 267
    invoke-direct {v4}, Lio/flutter/plugin/platform/q;-><init>()V

    .line 268
    .line 269
    .line 270
    iget-object v6, p3, Lio/flutter/plugin/platform/r;->j:Lio/flutter/plugin/platform/n;

    .line 271
    .line 272
    iput-object v6, v4, Lio/flutter/plugin/platform/q;->j:Lio/flutter/plugin/platform/n;

    .line 273
    .line 274
    iput-object p2, v4, Lio/flutter/plugin/platform/q;->n:Lio/flutter/embedding/engine/FlutterJNI;

    .line 275
    .line 276
    iput-object p2, p3, Lio/flutter/plugin/platform/r;->n:Lio/flutter/embedding/engine/FlutterJNI;

    .line 277
    .line 278
    iget-object v6, p0, Lb1/c;->x:Lb1/a;

    .line 279
    .line 280
    invoke-virtual {p2, v6}, Lio/flutter/embedding/engine/FlutterJNI;->addEngineLifecycleListener(Lb1/b;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, p3}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController(Lio/flutter/plugin/platform/r;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p2, v4}, Lio/flutter/embedding/engine/FlutterJNI;->setPlatformViewsController2(Lio/flutter/plugin/platform/q;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p2, v2}, Lio/flutter/embedding/engine/FlutterJNI;->setLocalizationPlugin(Lm1/a;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    .line 294
    .line 295
    invoke-virtual {p2, v5}, Lio/flutter/embedding/engine/FlutterJNI;->setDeferredComponentManager(Ld1/a;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p2, p5}, Lio/flutter/embedding/engine/FlutterJNI;->setSettingsChannel(Lk1/n;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 302
    .line 303
    .line 304
    move-result p5

    .line 305
    if-nez p5, :cond_3

    .line 306
    .line 307
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->attachToNative()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p2}, Lio/flutter/embedding/engine/FlutterJNI;->isAttached()Z

    .line 311
    .line 312
    .line 313
    move-result p5

    .line 314
    if-eqz p5, :cond_2

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    .line 318
    .line 319
    const-string p2, "FlutterEngine failed to attach to its native Object reference."

    .line 320
    .line 321
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    throw p1

    .line 325
    :cond_3
    :goto_1
    new-instance p5, Lio/flutter/embedding/engine/renderer/j;

    .line 326
    .line 327
    invoke-direct {p5, p2}, Lio/flutter/embedding/engine/renderer/j;-><init>(Lio/flutter/embedding/engine/FlutterJNI;)V

    .line 328
    .line 329
    .line 330
    iput-object p5, p0, Lb1/c;->b:Lio/flutter/embedding/engine/renderer/j;

    .line 331
    .line 332
    iput-object p3, p0, Lb1/c;->s:Lio/flutter/plugin/platform/r;

    .line 333
    .line 334
    iput-object v4, p0, Lb1/c;->t:Lio/flutter/plugin/platform/q;

    .line 335
    .line 336
    new-instance p2, LC/d;

    .line 337
    .line 338
    const/16 p5, 0x13

    .line 339
    .line 340
    const/4 v1, 0x0

    .line 341
    invoke-direct {p2, p5, v1}, LC/d;-><init>(IC)V

    .line 342
    .line 343
    .line 344
    iput-object p3, p2, LC/d;->k:Ljava/lang/Object;

    .line 345
    .line 346
    iput-object v4, p2, LC/d;->l:Ljava/lang/Object;

    .line 347
    .line 348
    iput-object p2, p0, Lb1/c;->u:LC/d;

    .line 349
    .line 350
    new-instance p2, LC0/b;

    .line 351
    .line 352
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 353
    .line 354
    .line 355
    move-result-object p3

    .line 356
    invoke-direct {p2, p3, p0, v0}, LC0/b;-><init>(Landroid/content/Context;Lb1/c;Lf1/c;)V

    .line 357
    .line 358
    .line 359
    iput-object p2, p0, Lb1/c;->d:LC0/b;

    .line 360
    .line 361
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 362
    .line 363
    .line 364
    move-result-object p3

    .line 365
    invoke-virtual {p3}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 366
    .line 367
    .line 368
    move-result-object p3

    .line 369
    invoke-virtual {v2, p3}, Lm1/a;->b(Landroid/content/res/Configuration;)V

    .line 370
    .line 371
    .line 372
    if-eqz p4, :cond_4

    .line 373
    .line 374
    iget-object p3, v0, Lf1/c;->e:LC/p;

    .line 375
    .line 376
    invoke-static {p3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    invoke-static {p0}, Le1/d;->B(Lb1/c;)V

    .line 380
    .line 381
    .line 382
    :cond_4
    invoke-static {p1, p0}, Le1/d;->e(Landroid/content/Context;Lt1/b;)V

    .line 383
    .line 384
    .line 385
    new-instance p1, Lo1/a;

    .line 386
    .line 387
    invoke-direct {p1, v3}, Lo1/a;-><init>(LC/d;)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p2, p1}, LC0/b;->a(Lh1/b;)V

    .line 391
    .line 392
    .line 393
    return-void
.end method
