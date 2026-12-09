#!/usr/bin/env bash
# LeetCode 練習用の実行スクリプト。使い方は ./run.sh help
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

JDK_VERSION="25.0.5.1+2-tem"

# 複数ファイルの source launcher（JEP 458）が使える Java 22 以上を探す
find_java() {
  if command -v java >/dev/null 2>&1; then
    local major
    major="$(java -XshowSettings:properties -version 2>&1 | awk -F'= ' '/java.specification.version/ {print $2}')"
    if [[ "$major" =~ ^[0-9]+$ ]] && (( major >= 22 )); then
      echo "java"
      return
    fi
  fi
  local candidate="$HOME/.sdkman/candidates/java/$JDK_VERSION/bin/java"
  if [[ -x "$candidate" ]]; then
    echo "$candidate"
    return
  fi
  for candidate in "$HOME"/.sdkman/candidates/java/2[2-9]*/bin/java; do
    if [[ -x "$candidate" ]]; then
      echo "$candidate"
      return
    fi
  done
  echo "Java 22 以上が見つかりません。sdk install java $JDK_VERSION を実行してください。" >&2
  exit 1
}

usage() {
  cat <<'EOF'
使い方:
  ./run.sh <番号>           自分の解答 problems/pXXXX_*/Solution.java を実行
  ./run.sh <番号> answer    模範解答 Answer.java を実行（a でも可）
  ./run.sh <番号> show      問題文 README.md を表示（s でも可）
  ./run.sh <番号> explain   解説 explanation.md を表示（e でも可）
  ./run.sh play             playground/Playground.java を実行
  ./run.sh list             問題一覧を表示
  ./run.sh all              すべての Answer.java を順に実行
  ./run.sh <ファイル.java>   任意の Java ファイルを実行

例:
  ./run.sh 1
  ./run.sh 1 a
  ./run.sh 206 show
EOF
}

find_problem_dir() {
  local num="$1"
  local padded
  padded="$(printf 'p%04d_' "$((10#$num))")"
  local dir
  for dir in problems/"$padded"*; do
    if [[ -d "$dir" ]]; then
      echo "$dir"
      return
    fi
  done
  echo "問題 $num が見つかりません。./run.sh list で一覧を確認してください。" >&2
  exit 1
}

run_java() {
  local file="$1"
  local java_cmd
  java_cmd="$(find_java)"
  "$java_cmd" "$file"
}

list_problems() {
  local dir title
  for dir in problems/p*/; do
    title="$(head -n 1 "$dir/README.md" | sed 's/^# //')"
    printf '  %s\n' "$title"
  done
}

cmd="${1:-help}"

case "$cmd" in
  help|-h|--help)
    usage
    ;;
  list|ls)
    list_problems
    ;;
  play|p)
    run_java playground/Playground.java
    ;;
  all)
    for dir in problems/p*/; do
      echo "===== $(head -n 1 "$dir/README.md" | sed 's/^# //') ====="
      run_java "$dir/Answer.java"
      echo
    done
    ;;
  *.java)
    run_java "$cmd"
    ;;
  *)
    if [[ ! "$cmd" =~ ^[0-9]+$ ]]; then
      usage
      exit 1
    fi
    dir="$(find_problem_dir "$cmd")"
    case "${2:-solution}" in
      solution|sol) run_java "$dir/Solution.java" ;;
      answer|a)     run_java "$dir/Answer.java" ;;
      show|s)       cat "$dir/README.md" ;;
      explain|e)    cat "$dir/explanation.md" ;;
      *)            usage; exit 1 ;;
    esac
    ;;
esac
