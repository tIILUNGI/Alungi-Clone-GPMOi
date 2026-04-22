/**
 * JSDoc model type declarations (front-end level)
 */

/** @typedef {{id:string,name:string,email:string,role:'USER'|'ADMIN',locale:string,timezone:string,avatarUrl:string,createdAt:string}} User */
/** @typedef {{id:string,code:string,title:string,description:string,level:string,domains:Array<{id:string,title:string,weight:number}>,passingScore:number,validityYears:number}} Certification */
/** @typedef {{id:string,certificationId:string,module:string,type:'video'|'pdf'|'link'|'file',title:string,url:string,duration?:number,order:number}} Material */
/** @typedef {{id:string,certificationId:string,domainId:string,type:'single'|'multiple'|'truefalse'|'match'|'fill'|'short',stem:string,choices?:Array<{id:string,text:string,isCorrect?:boolean}>,answerKey?:any,explanation?:string,difficulty?:string}} Question */
/** @typedef {{id:string,certificationId:string,durationMinutes:number,totalQuestions:number,rules:{randomize:boolean,negativeMarking:number|null,perDomain:Array<{domainId:string,count:number}>},attemptsLimit:number,cooldownDays:number,showExplanationsAfter:boolean}} ExamTemplate */
/** @typedef {{id:string,templateId:string,startsAt:string,endsAt:string,onDemand:boolean,seats:number|null,status:string}} ExamSession */
/** @typedef {{id:string,sessionId:string,userId:string,status:string,attemptId:string|null}} ExamAssignment */
/** @typedef {{id:string,assignmentId:string,startedAt:string,submittedAt:string|null,remainingSeconds:number,answers:Array<{questionId:string,value:any}>,score:number|null,sectionBreakdown:Array<{domainId:string,correct:number,total:number}>,passed:boolean|null}} ExamAttempt */
/** @typedef {{id:string,userId:string,certificationId:string,issuedAt:string,serial:string,qrUrl:string,status:'valid'|'revoked'}} Certificate */
/** @typedef {{id:string,userId:string,type:string,title:string,body:string,read:boolean,createdAt:string}} Notification */

// No runtime code; used for editor intellisense.
export {};