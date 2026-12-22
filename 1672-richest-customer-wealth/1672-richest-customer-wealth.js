/**
 * @param {number[][]} accounts
 * @return {number}
 */
var maximumWealth = function(accounts) {
    let maxWalth=0;
    for(let account of accounts){
       let total= account.reduce((sum,money)=>{
        return sum + money;
       })
       maxWalth=Math.max(maxWalth,total);
    }
    return maxWalth;
};