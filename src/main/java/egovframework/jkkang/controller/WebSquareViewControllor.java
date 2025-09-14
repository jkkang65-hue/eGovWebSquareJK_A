package egovframework.jkkang.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.json.simple.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import egovframework.jkkang.service.eGovWebSquareService;

@Controller
public class WebSquareViewControllor {
	private static final Logger LOGGER = Logger.getLogger("webApp");
	
	@Resource(name = "eGovWebSquareService")
	eGovWebSquareService egovService;
	
	/**
	 * WebSquare 페이지 로딩 컨트롤
	 * websquare.jsp, popup.html, i18n.jsp 접근 시 컨트롤.
	 * 화면파일의 경로(w2xPath)가 없을 경우 index.xml파일을 default로 셋팅. 
	 * @param model
	 * @param req
	 * @param res
	 * @return
	 */
	//@RequestMapping(value = { "/", "/jk.do", "websquare/popup.html", "websquare/*.do" })
	@RequestMapping(value = { "/", "/jk.do", "websquare/popup.html", "websquare/*.do" })
	public String init(Model model, HttpServletRequest req, HttpServletResponse res){
		String contextPath = req.getContextPath();
		String url = null;
		String page = null;

		try {
			url = getPageUrl(req.getRequestURI());
			page = req.getParameter("w2xPath");
		} catch (Exception e) {
			
		} finally {
			if (page == null) {
				page = contextPath + "/index.xml";
			}

			model.addAttribute("page", page);
		}
		
		System.out.println("Debug> init() is called...");
		System.out.println("Debug> page : " + page);
		System.out.println("Debug> url : " + url);

		return url;
	}
	
	/**
	 * WebSquare 관련 URL인지 확인 후 경로 return.
	 * 기본 값은 websquare.jsp
	 * @param urlPath
	 * @return
	 */
	private static String getPageUrl(String urlPath) {
		String view = "websquare";
		String[] urlArr = {"i18n","popup"};
		String url = urlPath.replaceAll("(.*websquare/)(.*)(.do|.html)", "$2");
		for(int i=0;i<urlArr.length;i++){
			if(urlArr[i].equals(url)){
				view = url;
				break;
			}
		}
		
		System.out.println("Debug> view : " + view);
		
		return "/websquare/"+view;
	}
	
	/**
	 * request, response 테스트용
	 * @param param
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/test.do", method = RequestMethod.GET)
	public JSONObject test(@RequestBody(required = false) Map param) throws Exception {
		JSONObject resObj = new JSONObject();
		Map sParam = null;
		Map resData1 = null;
		
		try {
			LOGGER.info("==== in /test.do request parameter ====");
			LOGGER.info(param);
			LOGGER.info("================================================");			
			sParam = (Map)param.get("dc_reqParam");
			
			LOGGER.info(sParam.get("name"));
			LOGGER.info("================================================");
			
			resObj.put("dc_userInfo", egovService.getUserInfo());
			
			resData1 = new HashMap();
			resData1.put("resName", "김고은");
			resData1.put("resBirthday", "19910702");
			resObj.put("resData", resData1);

			resObj.put("msg", "조회가 완료되었습니다.");
			resObj.put("msgCode", "S");
		} catch (Exception ex) {
			ex.printStackTrace();
			resObj.put("msg", "처리 도중 오류가 발생하였습니다.");
			resObj.put("msgCode", "E");
			resObj.put("msgDetail", ex);
		}
		
		return resObj;
	}
	
	/**
	 * 1일차 실습에 사용.
	 * Request데이터는 없으며 1건(Map)의 사용자 정보를 반환한다.
	 * @param NaN
	 * @return
	 * {
	 * 	"dc_userInfo": {
	 * 		"ZIP_CD": "135502",
	 * 		"ASSIGNED_TASK": null,
	 * 		"GENDER_CD": "F",
	 * 		"JOIN_DATE": "20160702",
	 * 		"DUTY_CD": "04",
	 * 		"UPDATED_DATE": "2016-12-07",
	 * 		"ADDRESS2": " 995∼1002",
	 * 		"CREATED_DATE": "2016-12-07",
	 * 		"EMP_CD": 10001998,
	 * 		"ADDRESS1": "서울 강남구 대치3동",
	 * 		"ROLE_CD": "05",
	 * 		"POSITION_CD": "04",
	 * 		"EMP_NM": "연나빈",
	 * 		"EMAIL": "koho567@inswave03.com"
	 * 	},
	 * 	"msgCode": "S",
	 * 	"msg": "조회가 완료되었습니다."
	 * }
	 * @throws Exception
	 */
	//, method = RequestMethod.POST
	@RequestMapping(value = "/training/getUserInfo.do")
//	public @ResponseBody Map<String, Object> testJsonMap(@RequestBody Map<String, Object> param) {
//	@SuppressWarnings({ "rawtypes", "unchecked" })
	public @ResponseBody JSONObject getMember(@RequestBody(required = false) Map param) throws Exception {
		JSONObject resObj = new JSONObject();
		Map sParam = null;
		
		System.out.println("         #");
		System.out.println("         #");
		System.out.println("         #");
		System.out.println("         #");
		System.out.println("         #");
		System.out.println("         #");
		
		try {
			resObj.put("dc_userInfo", egovService.getUserInfo());

			resObj.put("msg", "조회가 완료되었습니다.");
			resObj.put("msgCode", "S");
		} catch (Exception ex) {
			ex.printStackTrace();
			resObj.put("msg", "처리 도중 오류가 발생하였습니다.");
			resObj.put("msgCode", "E");
			resObj.put("msgDetail", ex);
		}
		
		System.out.println("Debug> %%%%%%%%%%%%%%%%%%  ");
		System.out.println("Debug> resObj : " + resObj);
		
		return resObj;
	}
	
	/**
	 * <pre>
	 * 코드값을 가져온다.
	 * 코드별 key를 분리하여 반환.(return 예시 참조)
	 * 
	 * @param param
	 *   - dc_reqCode : 코드 조회 파라메터
	 *     - GRP_CD : 조회할 코드값. ,로 구분.
	 * 예시 ) {"dc_reqCode":{ "GRP_CD":"101,02" }}
	 * @return 
	 * {
	 * 	"dc_code101": [
	 * 		{
	 * 			"GRP_CD": "101",
	 * 			"COM_CD": "M",
	 * 			"CODE_NM": "남"
	 * 		},
	 * 		{
	 * 			"GRP_CD": "101",
	 * 			"COM_CD": "F",
	 * 			"CODE_NM": "여"
	 * 		}
	 * 	],
	 * 	"dc_code02": [
	 * 		{
	 * 			"GRP_CD": "02",
	 * 			"COM_CD": "02",
	 * 			"CODE_NM": "이사"
	 * 		},
	 * 		{
	 * 			"GRP_CD": "02",
	 * 			"COM_CD": "07",
	 * 			"CODE_NM": "사원"
	 * 		}
	 * 	],
	 * 	"msgCode": "S",
	 * 	"msg": "공통코드 조회가 완료되었습니다."
	 * }
	 * @throws Exception
	 * </pre>
	 */
	@RequestMapping("/training/getCodeList.do")
	public JSONObject getCodeList(@RequestBody Map param) throws Exception {
		JSONObject resObj = new JSONObject();
		Map commonCode;
		String GRP_CD;
		String dataIdPrefix = "dc_code";
		String[] selectCodeList;
		try {
			commonCode = (Map) param.get("dc_reqCode");
			GRP_CD = (String)commonCode.get("GRP_CD");
			
			if(GRP_CD != null){
				GRP_CD = GRP_CD.replaceAll(" ", "");
			}
			
			selectCodeList = GRP_CD.split(",");
			commonCode.put("CODE", selectCodeList);
			
			List codeList = egovService.selectCodeList(commonCode);
			
			//여러건의 code를 가져올 때 code별로 객체 생성
			if(selectCodeList.length > 1){
				int size = codeList.size();
				String preCode = "";
				List codeGrpList = null;
				for (int i = 0; i < size; i++ ){
					Map codeMap = (Map)codeList.remove(0);
					String grp_cd = (String)codeMap.get("GRP_CD");
					if ( !preCode.equals(grp_cd)){
						if ( codeGrpList != null ){
							resObj.put(dataIdPrefix + preCode, codeGrpList);
						}
						preCode = grp_cd;
						codeGrpList = new ArrayList();
						codeGrpList.add(codeMap);
					} else {
						codeGrpList.add(codeMap);
					}
					
					if ( i ==  size-1 ){
						resObj.put(dataIdPrefix + preCode, codeGrpList);
					}
				}
			}else{
				resObj.put(dataIdPrefix + selectCodeList[0], codeList);
			}
			
			
			resObj.put("msg", "공통코드 조회가 완료되었습니다.");
			resObj.put("msgCode", "S");
		} catch (Exception ex) {
			ex.printStackTrace();
			resObj.put("msg", "공통코드 조회도중 오류가 발생하였습니다.");
			resObj.put("msgCode", "E");
			resObj.put("msgDetail", ex);
		}

		return resObj;
	}
	
	@RequestMapping("/training/testJsonMap.do")
//	@RequestMapping(value = "/training/getUserInfo.do")
	public @ResponseBody Map<String, Object> testJsonMap() {
		Map<String, Object> result = new HashMap<String, Object>();

		List<Object> userList = new ArrayList<Object>();

		Map<String, Object> header = new HashMap<String, Object>();
		header.put("resultCode", "001");
		header.put("resultMessage", "성공했습니다.");

		Map<String, Object> user1 = new HashMap<String, Object>();
		user1.put("id", "001");
		user1.put("name", "홍길동");
		user1.put("tel", "010-4232-7431");
		userList.add(user1);

		Map<String, Object> user2 = new HashMap<String, Object>();
		user2.put("id", "002");
		user2.put("name", "허균");
		user2.put("tel", "010-4421-5421");
		userList.add(user2);

		result.put("header", header);
		result.put("data", userList);

		return result;
	}
	
}