# 家族向けTODO管理アプリ（FamStep）
## 概要
家族で目標管理・ポイント管理を行うWebアプリケーションです。
子どもはタスクを達成することでポイントを獲得し、成長を可視化できます。
親はタスクの作成・編集・削除やポイント設定を行い、子どもの行動をサポートします。

## 開発背景
日常生活の中で「やるべきこと」を楽しく継続できる仕組みを作りたいと考え、本アプリを開発しました。
特に、子どもが達成感を得ながら主体的に行動できるよう、ポイント制度を導入しています。

## 想定ユーザー
👨‍👩‍👧 親ユーザー：タスク管理・ポイント設定

👦 子ユーザー：タスク実行・達成・ポイント獲得

## 使用技術
フロントエンド
HTML / CSS
JavaScript

バックエンド
Java
Spring Boot
Thymeleaf
データベース
MySQL

## 主な機能
### 認証・認可
ログイン / ログアウト機能
セッション管理（HttpSession）

Interceptorによるアクセス制御
未ログインアクセスの防止
親ユーザー専用機能の制限

### TODO管理機能
親ユーザー：
タスクの作成・編集・削除
子どもごとのタスク管理

子ユーザー：
タスクの完了処理
ポイント獲得

### ポイント管理
タスク達成時にポイント付与

子どもの成長の可視化

## 設計の工夫（アピールポイント）
### ① Interceptorによる責務分離
Controllerに書いていた認証・認可ロジックをInterceptorに移行し、
Controllerを「業務処理のみ」に整理しました。

Before：
Controller = 認証 + 認可 + 業務処理

After：
Interceptor = 認証・認可
Controller   = 業務処理のみ


### ② Interceptorの順序設計（order）
複数のInterceptorを導入し、責務ごとに順序を設計しました。
1. LoginCheckInterceptor（ログイン確認）
2. ParentOnlyInterceptor（親権限チェック）

👉 前提条件を順番に保証する設計により、
安全かつ拡張しやすい構成にしています。

### ③ URL設計とロールの分離
親専用操作を /todo/edit/** に統一し、
URL構造と権限を一致させる設計にしました。

/todo/edit/**  → 親専用

/todo/complete → 子専用


### ④ セッション管理の工夫
getSession(false) を用いて不要なセッション生成を防止

ログアウト時に session.invalidate() を実行し、安全性を確保

## 画面イメージ
### 親ユーザートップ
![親トップ](docs/images/parent-top.png)

### TODO編集画面
![TODO編集](docs/images/todoEdit.png)

### ポイント編集画面
![point編集](docs/images/pointEdit.png)

### 子ユーザートップ
![子トップ](docs/images/child-top.png)

### レベルアップ&目標ポイント達成演出
![levelup](docs/images/complete-levelup.gif)

## 今後の改善点
- アニメーション演出の強化（達成時の演出など）
- レスポンシブ対応
- Spring Securityの導入
- API化（Reactとの完全分離）

## 学び・気づき
- Interceptorを使うことで、責務分離の重要性を実感した
- セッション管理の理解が深まり、「状態を持つ設計」の難しさを学んだ
- URL設計と権限制御を一致させることで、シンプルで強い設計になることを理解した

